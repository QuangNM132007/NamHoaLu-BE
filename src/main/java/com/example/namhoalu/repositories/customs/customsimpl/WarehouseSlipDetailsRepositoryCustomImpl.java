package com.example.namhoalu.repositories.customs.customsimpl;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.repositories.customs.WarehouseSlipDetailsRepositoryCustom;
import com.example.namhoalu.service.model.warehouse_slips.InventoryNxtReportResponseDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class WarehouseSlipDetailsRepositoryCustomImpl implements WarehouseSlipDetailsRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override
    public BigDecimal calculateCurrentStock(String maKhThue, Integer maHangHoa) {
        return calculateCurrentStockExcludingSlip(maKhThue, maHangHoa, null);
    }

    @Override
    public BigDecimal calculateCurrentStockExcludingSlip(String maKhThue, Integer maHangHoa, String excludeSlipId) {
        BigDecimal tongNhap = sumQuantityByType(maKhThue, maHangHoa, "N", excludeSlipId);
        BigDecimal tongXuat = sumQuantityByType(maKhThue, maHangHoa, "X", excludeSlipId);
        return tongNhap.subtract(tongXuat);
    }

    private BigDecimal sumQuantityByType(String maKhThue, Integer maHangHoa, String loai, String excludeSlipId) {
        StringBuilder sql = new StringBuilder("SELECT SUM(ct.SL) "
                + "FROM NHAPXUAT_CHITIET ct "
                + "JOIN NHAPXUAT nx ON ct.NhapXuatId = nx.Id "
                + "WHERE nx.MaKHThue = :maKhThue "
                + "AND ct.MaHH = :maHangHoa "
                + "AND nx.Loai = :loai "
                + "AND nx.Status = :status "
                + "AND ct.Status = :status ");

        if (StringUtils.hasText(excludeSlipId)) {
            sql.append("AND nx.Id <> :excludeSlipId ");
        }

        Query query = em.createNativeQuery(sql.toString());
        query.setParameter("maKhThue", maKhThue);
        query.setParameter("maHangHoa", maHangHoa);
        query.setParameter("loai", loai);
        query.setParameter("status", ActiveInactiveStatus.ACTIVE.name());
        if (StringUtils.hasText(excludeSlipId)) {
            query.setParameter("excludeSlipId", excludeSlipId);
        }

        Object result = query.getSingleResult();
        if (result == null) {
            return BigDecimal.ZERO;
        }
        return new BigDecimal(result.toString());
    }

    @Override

    public List<InventoryNxtReportResponseDTO> getNxtReport(String maKhThue, LocalDateTime tuNgay, LocalDateTime denNgay) {
        String sql = "SELECT "
                + "    hh.MaHangHoa, "
                + "    hh.TenHH, "
                + "    hh.dvt, "
                + "    SUM(CASE "
                + "        WHEN nx.Ngay < :tuNgay AND nx.Loai = N'N' THEN ct.SL "
                + "        WHEN nx.Ngay < :tuNgay AND nx.Loai = N'X' THEN -ct.SL "
                + "        ELSE 0 "
                + "    END) AS TonDauKy, "
                + "    SUM(CASE "
                + "        WHEN nx.Ngay BETWEEN :tuNgay AND :denNgay AND nx.Loai = N'N' THEN ct.SL "
                + "        ELSE 0 "
                + "    END) AS NhapTrongKy, "
                + "    SUM(CASE "
                + "        WHEN nx.Ngay BETWEEN :tuNgay AND :denNgay AND nx.Loai = N'X' THEN ct.SL "
                + "        ELSE 0 "
                + "    END) AS XuatTrongKy "
                + "FROM NHAPXUAT_CHITIET ct "
                + "JOIN NHAPXUAT nx ON ct.NhapXuatId = nx.Id "
                + "JOIN HANGHOA hh ON ct.MaHH = hh.MaHangHoa "
                + "WHERE nx.MaKHThue = :maKhThue "
                + "  AND nx.Ngay <= :denNgay "
                + "  AND nx.Status = :status "
                + "  AND ct.Status = :status "
                + "GROUP BY hh.MaHangHoa, hh.TenHH, hh.dvt "
                + "ORDER BY hh.MaHangHoa ASC";

        Query query = em.createNativeQuery(sql);
        query.setParameter("maKhThue", maKhThue);
        query.setParameter("tuNgay", tuNgay);
        query.setParameter("denNgay", denNgay);
        query.setParameter("status", ActiveInactiveStatus.ACTIVE.name());

        List<Object[]> rows = query.getResultList();
        List<InventoryNxtReportResponseDTO> reportList = new ArrayList<>();

        for (Object[] row : rows) {
            Integer maHangHoa = ((Number) row[0]).intValue();
            String tenHangHoa = row[1] != null ? row[1].toString() : "";
            String donViTinh = row[2] != null ? row[2].toString() : "";

            BigDecimal tonDauKy = row[3] != null ? new BigDecimal(row[3].toString()) : BigDecimal.ZERO;
            BigDecimal nhapTrongKy = row[4] != null ? new BigDecimal(row[4].toString()) : BigDecimal.ZERO;
            BigDecimal xuatTrongKy = row[5] != null ? new BigDecimal(row[5].toString()) : BigDecimal.ZERO;
            BigDecimal tonCuoiKy = tonDauKy.add(nhapTrongKy).subtract(xuatTrongKy);

            reportList.add(InventoryNxtReportResponseDTO.builder()
                    .maHangHoa(maHangHoa)
                    .tenHangHoa(tenHangHoa)
                    .donViTinh(donViTinh)
                    .tonDauKy(tonDauKy)
                    .nhapTrongKy(nhapTrongKy)
                    .xuatTrongKy(xuatTrongKy)
                    .tonCuoiKy(tonCuoiKy)
                    .build());
        }

        return reportList;
    }
}
