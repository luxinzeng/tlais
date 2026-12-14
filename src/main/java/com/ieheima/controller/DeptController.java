package com.ieheima.controller;

import com.ieheima.pojo.Dept;
import com.ieheima.pojo.Result;
import com.ieheima.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DeptController {

    @Autowired
    private DeptService deptService;

//    @RequestMapping(value = "/depts",method = RequestMethod.GET)
    @GetMapping("/depts")
    public Result list(){
        System.out.println("查询全部部门数据");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }

    @DeleteMapping("/depts")
    public Result deleteBydeptId(@RequestParam("id") Integer deptId){
        System.out.println("删除部门数据"+ deptId);
        deptService.deleteBydeptId(deptId);
        return Result.success();
    }

    //我在这个方法上的路径注解上出了错误
    @PostMapping("/depts")
    public Result insertDept(@RequestBody Dept dept){
        System.out.println("添加部门数据"+ dept);
        deptService.insertDeptId(dept);
        return Result.success();
    }

    //我在这个方法上的路径注解上出了错误
    @GetMapping("/depts/{id}")
    public Result getInfo(@PathVariable("id") Integer deptId){
        System.out.println("查询部门数据"+ deptId);
        Dept dept = deptService.getById(deptId);
        return Result.success(dept);
    }

    //我在这个方法上的路径注解上出了错误
    @PutMapping("/depts")
    public Result updateDept(@RequestBody Dept dept){
        System.out.println("修改部门数据"+ dept);
        deptService.updateById(dept);
        return Result.success();
    }
}
