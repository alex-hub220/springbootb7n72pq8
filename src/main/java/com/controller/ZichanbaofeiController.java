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

import com.entity.ZichanbaofeiEntity;
import com.entity.view.ZichanbaofeiView;

import com.service.ZichanbaofeiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 资产报废
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-29 21:21:53
 */
@RestController
@RequestMapping("/zichanbaofei")
public class ZichanbaofeiController {
    @Autowired
    private ZichanbaofeiService zichanbaofeiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZichanbaofeiEntity zichanbaofei,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			zichanbaofei.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<ZichanbaofeiEntity> ew = new EntityWrapper<ZichanbaofeiEntity>();


        //查询结果
		PageUtils page = zichanbaofeiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zichanbaofei), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ZichanbaofeiEntity zichanbaofei,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date baofeishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date baofeishijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ZichanbaofeiEntity> ew = new EntityWrapper<ZichanbaofeiEntity>();
        if(baofeishijianstart!=null) ew.ge("baofeishijian", baofeishijianstart);
        if(baofeishijianend!=null) ew.le("baofeishijian", baofeishijianend);

        //查询结果
		PageUtils page = zichanbaofeiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zichanbaofei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZichanbaofeiEntity zichanbaofei){
       	EntityWrapper<ZichanbaofeiEntity> ew = new EntityWrapper<ZichanbaofeiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zichanbaofei, "zichanbaofei"));
        return R.ok().put("data", zichanbaofeiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZichanbaofeiEntity zichanbaofei){
        EntityWrapper< ZichanbaofeiEntity> ew = new EntityWrapper< ZichanbaofeiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zichanbaofei, "zichanbaofei"));
		ZichanbaofeiView zichanbaofeiView =  zichanbaofeiService.selectView(ew);
		return R.ok("查询资产报废成功").put("data", zichanbaofeiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZichanbaofeiEntity zichanbaofei = zichanbaofeiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zichanbaofei,deSens);
        return R.ok().put("data", zichanbaofei);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZichanbaofeiEntity zichanbaofei = zichanbaofeiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zichanbaofei,deSens);
        return R.ok().put("data", zichanbaofei);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增资产报废")
    public R save(@RequestBody ZichanbaofeiEntity zichanbaofei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zichanbaofei);
        zichanbaofeiService.insert(zichanbaofei);
        return R.ok().put("data",zichanbaofei.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增资产报废")
    @RequestMapping("/add")
    public R add(@RequestBody ZichanbaofeiEntity zichanbaofei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zichanbaofei);
        zichanbaofeiService.insert(zichanbaofei);
        return R.ok().put("data",zichanbaofei.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改资产报废")
    public R update(@RequestBody ZichanbaofeiEntity zichanbaofei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zichanbaofei);
        //全部更新
        zichanbaofeiService.updateById(zichanbaofei);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核资产报废")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ZichanbaofeiEntity> list = new ArrayList<ZichanbaofeiEntity>();
        for(Long id : ids) {
            ZichanbaofeiEntity zichanbaofei = zichanbaofeiService.selectById(id);
            zichanbaofei.setSfsh(sfsh);
            zichanbaofei.setShhf(shhf);
            list.add(zichanbaofei);
        }
        zichanbaofeiService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除资产报废")
    public R delete(@RequestBody Long[] ids){
        zichanbaofeiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
