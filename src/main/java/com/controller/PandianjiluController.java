package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.utils.*;
import com.service.*;
import com.entity.*;
import com.entity.view.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;
import com.annotation.SysLog;

import com.entity.PandianjiluEntity;
import com.entity.view.PandianjiluView;

import com.service.PandianjiluService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 盘点记录
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-29 21:21:53
 */
@RestController
@RequestMapping("/pandianjilu")
public class PandianjiluController {
    @Autowired
    private PandianjiluService pandianjiluService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,PandianjiluEntity pandianjilu,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<PandianjiluEntity> ew = new EntityWrapper<PandianjiluEntity>();


        //查询结果
		PageUtils page = pandianjiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, pandianjilu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,PandianjiluEntity pandianjilu,
                @RequestParam(required = false) Double pandianshuliangstart,
                @RequestParam(required = false) Double pandianshuliangend,
                @RequestParam(required = false) Double zichanshuliangstart,
                @RequestParam(required = false) Double zichanshuliangend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date pandianshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date pandianshijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<PandianjiluEntity> ew = new EntityWrapper<PandianjiluEntity>();
        if(pandianshuliangstart!=null) ew.ge("pandianshuliang", pandianshuliangstart);
        if(pandianshuliangend!=null) ew.le("pandianshuliang", pandianshuliangend);
        if(zichanshuliangstart!=null) ew.ge("zichanshuliang", zichanshuliangstart);
        if(zichanshuliangend!=null) ew.le("zichanshuliang", zichanshuliangend);
        if(pandianshijianstart!=null) ew.ge("pandianshijian", pandianshijianstart);
        if(pandianshijianend!=null) ew.le("pandianshijian", pandianshijianend);

        //查询结果
		PageUtils page = pandianjiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, pandianjilu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( PandianjiluEntity pandianjilu){
       	EntityWrapper<PandianjiluEntity> ew = new EntityWrapper<PandianjiluEntity>();
      	ew.allEq(MPUtil.allEQMapPre( pandianjilu, "pandianjilu"));
        return R.ok().put("data", pandianjiluService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(PandianjiluEntity pandianjilu){
        EntityWrapper< PandianjiluEntity> ew = new EntityWrapper< PandianjiluEntity>();
 		ew.allEq(MPUtil.allEQMapPre( pandianjilu, "pandianjilu"));
		PandianjiluView pandianjiluView =  pandianjiluService.selectView(ew);
		return R.ok("查询盘点记录成功").put("data", pandianjiluView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        PandianjiluEntity pandianjilu = pandianjiluService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(pandianjilu,deSens);
        return R.ok().put("data", pandianjilu);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        PandianjiluEntity pandianjilu = pandianjiluService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(pandianjilu,deSens);
        return R.ok().put("data", pandianjilu);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增盘点记录")
    public R save(@RequestBody PandianjiluEntity pandianjilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(pandianjilu);
        pandianjiluService.insert(pandianjilu);
        return R.ok().put("data",pandianjilu.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增盘点记录")
    @RequestMapping("/add")
    public R add(@RequestBody PandianjiluEntity pandianjilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(pandianjilu);
        pandianjiluService.insert(pandianjilu);
        return R.ok().put("data",pandianjilu.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改盘点记录")
    public R update(@RequestBody PandianjiluEntity pandianjilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(pandianjilu);
        //全部更新
        pandianjiluService.updateById(pandianjilu);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除盘点记录")
    public R delete(@RequestBody Long[] ids){
        pandianjiluService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
