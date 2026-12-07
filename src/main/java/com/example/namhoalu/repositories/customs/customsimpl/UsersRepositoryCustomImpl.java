package com.example.namhoalu.repositories.customs.customsimpl;

import com.example.namhoalu.repositories.customs.UsersRepositoryCustom;
import com.example.namhoalu.repositories.entity.UsersEntity;
import com.example.namhoalu.service.model.Users.UsersSearchRequestDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.List;

@Repository
public class UsersRepositoryCustomImpl implements UsersRepositoryCustom {
    @PersistenceContext
    private EntityManager em;

    public List<UsersEntity> getUsersDynamic(UsersSearchRequestDTO usersSearchRequestDTO) {
        StringBuilder sql = new StringBuilder("select * from USERS where 1=1  ");
        StringBuilder where = new StringBuilder();

        if (StringUtils.hasText(usersSearchRequestDTO.getUsername())) {
            where.append(" and username like '% " + usersSearchRequestDTO.getUsername() + "%'");
        }
        if (StringUtils.hasText(usersSearchRequestDTO.getRole())) {
            where.append(" and role like '% " + usersSearchRequestDTO.getRole() + "%'");
        }
        if (StringUtils.hasText(usersSearchRequestDTO.getFullName())) {
            where.append(" and full_name like '%  " + usersSearchRequestDTO.getFullName() + "%'");
        }
        if (StringUtils.hasText(usersSearchRequestDTO.getEmail())) {
            where.append(" and email like '%  " + usersSearchRequestDTO.getEmail() + "%'");
        }
        if (StringUtils.hasText(usersSearchRequestDTO.getPhone())) {
            where.append(" and phone like '%  " + usersSearchRequestDTO.getPhone() + "%'");
        }
        sql.append(where);
        return em.createNativeQuery(sql.toString(), UsersEntity.class).getResultList();
    }
}
