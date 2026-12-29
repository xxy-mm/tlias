package com.example.mapper;


import com.example.pojo.Department;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DepartmentMapper {
    @Select("select * from dept order by update_time desc")
    List<Department> listAll();

    @Delete("delete from dept where id = #{id}")
    int deleteById(@Param("id") Long id);

    @Insert("insert into dept (name, create_time, update_time) values (#{name}, #{createTime}, #{updateTime})")
    int insert(Department department);

    @Update("update dept set name=#{name}, update_time=#{updateTime} where id=#{id}")
    int update(Department department);

    @Select("select id, name,create_time, update_time from dept where id=#{id}")
    Department getById(@Param("id") Long id);
}
