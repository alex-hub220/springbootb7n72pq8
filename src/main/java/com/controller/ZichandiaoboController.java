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

import com.entity.ZichandiaoboEntity;
import com.entity.view.ZichandiaoboView;

import com.service.ZichandiaoboService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 资产调拨
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-29 21:21:52
 */
@RestController
@RequestMapping("/zichandiaobo")
public class ZichandiaoboController {
    @Autowired
    private ZichandiaoboService zichandiaoboService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZichandiaoboEntity zichandiaobo,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			zichandiaobo.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<ZichandiaoboEntity> ew = new EntityWrapper<ZichandiaoboEntity>();


        //查询结果
		PageUtils page = zichandiaoboService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zichandiaobo), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ZichandiaoboEntity zichandiaobo,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date diaoboshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date diaoboshijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ZichandiaoboEntity> ew = new EntityWrapper<ZichandiaoboEntity>();
        if(diaoboshijianstart!=null) ew.ge("diaoboshijian", diaoboshijianstart);
        if(diaoboshijianend!=null) ew.le("diaoboshijian", diaoboshijianend);

        //查询结果
		PageUtils page = zichandiaoboService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zichandiaobo), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZichandiaoboEntity zichandiaobo){
       	EntityWrapper<ZichandiaoboEntity> ew = new EntityWrapper<ZichandiaoboEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zichandiaobo, "zichandiaobo"));
        return R.ok().put("data", zichandiaoboService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZichandiaoboEntity zichandiaobo){
        EntityWrapper< ZichandiaoboEntity> ew = new EntityWrapper< ZichandiaoboEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zichandiaobo, "zichandiaobo"));
		ZichandiaoboView zichandiaoboView =  zichandiaoboService.selectView(ew);
		return R.ok("查询资产调拨成功").put("data", zichandiaoboView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZichandiaoboEntity zichandiaobo = zichandiaoboService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zichandiaobo,deSens);
        return R.ok().put("data", zichandiaobo);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZichandiaoboEntity zichandiaobo = zichandiaoboService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zichandiaobo,deSens);
        return R.ok().put("data", zichandiaobo);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增资产调拨")
    public R save(@RequestBody ZichandiaoboEntity zichandiaobo, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zichandiaobo);
        zichandiaoboService.insert(zichandiaobo);
        return R.ok().put("data",zichandiaobo.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增资产调拨")
    @RequestMapping("/add")
    public R add(@RequestBody ZichandiaoboEntity zichandiaobo, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zichandiaobo);
        zichandiaoboService.insert(zichandiaobo);
        return R.ok().put("data",zichandiaobo.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改资产调拨")
    public R update(@RequestBody ZichandiaoboEntity zichandiaobo, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zichandiaobo);
        //全部更新
        zichandiaoboService.updateById(zichandiaobo);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核资产调拨")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ZichandiaoboEntity> list = new ArrayList<ZichandiaoboEntity>();
        for(Long id : ids) {
            ZichandiaoboEntity zichandiaobo = zichandiaoboService.selectById(id);
            zichandiaobo.setSfsh(sfsh);
            zichandiaobo.setShhf(shhf);
            list.add(zichandiaobo);
        }
        zichandiaoboService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除资产调拨")
    public R delete(@RequestBody Long[] ids){
        zichandiaoboService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
