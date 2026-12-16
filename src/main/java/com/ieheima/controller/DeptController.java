package com.ieheima.controller;

import com.ieheima.pojo.Dept;
import com.ieheima.pojo.Result;
import com.ieheima.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;

@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {

//    private static final Logger log = (Logger) LoggerFactory.getLogger(DeptController.class);

    @Autowired
    private DeptService deptService;

//    @RequestMapping(value = "/depts",method = RequestMethod.GET)
    @GetMapping()
    public Result list(){
        log.info("查询全部部门数据");
//        System.out.println("查询全部部门数据");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }

    @DeleteMapping()
    public Result deleteBydeptId(@RequestParam("id") Integer deptId){
        log.info("删除部门数据:{}", deptId);
//        System.out.println("删除部门数据"+ deptId);
        deptService.deleteBydeptId(deptId);
        return Result.success();
    }

    //我在这个方法上的路径注解上出了错误
    @PostMapping()
    public Result insertDept(@RequestBody Dept dept){
        log.info("插入部门数据:{}", dept);
//        System.out.println("添加部门数据"+ dept);
        deptService.insertDeptId(dept);
        return Result.success();
    }

    //我在这个方法上的路径注解上出了错误
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable("id") Integer deptId){
        log.info("查询部门数据:{}", deptId);
//        System.out.println("查询部门数据"+ deptId);
        Dept dept = deptService.getById(deptId);
        return Result.success(dept);
    }

    //我在这个方法上的路径注解上出了错误
    @PutMapping()
    public Result updateDept(@RequestBody Dept dept){
        log.info("修改部门数据:{}", dept);
//        System.out.println("修改部门数据"+ dept);
        deptService.updateById(dept);
        return Result.success();
    }
}
