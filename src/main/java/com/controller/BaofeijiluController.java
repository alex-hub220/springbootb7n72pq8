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

import com.entity.BaofeijiluEntity;
import com.entity.view.BaofeijiluView;

import com.service.BaofeijiluService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 报废记录
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-29 21:21:53
 */
@RestController
@RequestMapping("/baofeijilu")
public class BaofeijiluController {
    @Autowired
    private BaofeijiluService baofeijiluService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,BaofeijiluEntity baofeijilu,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<BaofeijiluEntity> ew = new EntityWrapper<BaofeijiluEntity>();


        //查询结果
		PageUtils page = baofeijiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, baofeijilu), params), params));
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
    public R list(@RequestParam Map<String, Object> params,BaofeijiluEntity baofeijilu,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date baofeiriqistart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date baofeiriqiend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jilushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jilushijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<BaofeijiluEntity> ew = new EntityWrapper<BaofeijiluEntity>();
        if(baofeiriqistart!=null) ew.ge("baofeiriqi", baofeiriqistart);
        if(baofeiriqiend!=null) ew.le("baofeiriqi", baofeiriqiend);
        if(jilushijianstart!=null) ew.ge("jilushijian", jilushijianstart);
        if(jilushijianend!=null) ew.le("jilushijian", jilushijianend);

        //查询结果
		PageUtils page = baofeijiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, baofeijilu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( BaofeijiluEntity baofeijilu){
       	EntityWrapper<BaofeijiluEntity> ew = new EntityWrapper<BaofeijiluEntity>();
      	ew.allEq(MPUtil.allEQMapPre( baofeijilu, "baofeijilu"));
        return R.ok().put("data", baofeijiluService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(BaofeijiluEntity baofeijilu){
        EntityWrapper< BaofeijiluEntity> ew = new EntityWrapper< BaofeijiluEntity>();
 		ew.allEq(MPUtil.allEQMapPre( baofeijilu, "baofeijilu"));
		BaofeijiluView baofeijiluView =  baofeijiluService.selectView(ew);
		return R.ok("查询报废记录成功").put("data", baofeijiluView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        BaofeijiluEntity baofeijilu = baofeijiluService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(baofeijilu,deSens);
        return R.ok().put("data", baofeijilu);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        BaofeijiluEntity baofeijilu = baofeijiluService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(baofeijilu,deSens);
        return R.ok().put("data", baofeijilu);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增报废记录")
    public R save(@RequestBody BaofeijiluEntity baofeijilu, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(baofeijiluService.selectCount(new EntityWrapper<BaofeijiluEntity>().eq("baofeibianhao", baofeijilu.getBaofeibianhao()))>0) {
            return R.error("报废编号已存在");
        }
        //ValidatorUtils.validateEntity(baofeijilu);
        baofeijiluService.insert(baofeijilu);
        return R.ok().put("data",baofeijilu.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增报废记录")
    @RequestMapping("/add")
    public R add(@RequestBody BaofeijiluEntity baofeijilu, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(baofeijiluService.selectCount(new EntityWrapper<BaofeijiluEntity>().eq("baofeibianhao", baofeijilu.getBaofeibianhao()))>0) {
            return R.error("报废编号已存在");
        }
        //ValidatorUtils.validateEntity(baofeijilu);
        baofeijiluService.insert(baofeijilu);
        return R.ok().put("data",baofeijilu.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改报废记录")
    public R update(@RequestBody BaofeijiluEntity baofeijilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(baofeijilu);
        //验证字段唯一性，否则返回错误信息
        if(baofeijiluService.selectCount(new EntityWrapper<BaofeijiluEntity>().ne("id", baofeijilu.getId()).eq("baofeibianhao", baofeijilu.getBaofeibianhao()))>0) {
            return R.error("报废编号已存在");
        }
        //全部更新
        baofeijiluService.updateById(baofeijilu);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除报废记录")
    public R delete(@RequestBody Long[] ids){
        baofeijiluService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
