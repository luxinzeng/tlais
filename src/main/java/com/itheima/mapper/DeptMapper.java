package com.itheima.mapper;

import com.itheima.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {
    /*
    * 查询所有的部门数据
    * */
//    @Results({
//            @Result(column = "create_time" , property = "createTime"),
//            @Result(column = "update_time" , property = "updateTime")
//    })
    @Select("SELECT id,name,create_time,update_time FROM dept ORDER BY update_time DESC")
    List<Dept> findAll();

    @Delete("delete from dept where id = #{id}")
    void deleteBydeptId(int id);

    @Insert("insert into dept(name, create_time, update_time) values(#{name},#{createTime},#{updateTime})")
    void insertDeptId(Dept dept);

    @Select("SELECT id,name,create_time,update_time FROM dept where id = #{deptid}")
    Dept getById(int deptid);

    @Update("update dept set name = #{name},update_time = #{updateTime} where id = #{id}")
    void updateById(Dept dept);

//    String getByDeptId(Integer deptId);
}
