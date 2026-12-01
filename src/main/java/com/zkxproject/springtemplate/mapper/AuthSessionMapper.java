package com.zkxproject.springtemplate.mapper;

import com.zkxproject.springtemplate.entity.AuthSession;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AuthSessionMapper {
    int insertSession(AuthSession authSession);

    AuthSession selectById(@Param("id") String id);

    int revoke(@Param("id") String id);
}
