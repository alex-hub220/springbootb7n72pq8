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

import com.entity.ZichanguihaiEntity;
import com.entity.view.ZichanguihaiView;

import com.service.ZichanguihaiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 资产归还
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-29 21:21:52
 */
@RestController
@RequestMapping("/zichanguihai")
public class ZichanguihaiController {
    @Autowired
    private ZichanguihaiService zichanguihaiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZichanguihaiEntity zichanguihai,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			zichanguihai.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<ZichanguihaiEntity> ew = new EntityWrapper<ZichanguihaiEntity>();


        //查询结果
		PageUtils page = zichanguihaiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zichanguihai), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ZichanguihaiEntity zichanguihai,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jieyongshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jieyongshijianend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date guihaishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date guihaishijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ZichanguihaiEntity> ew = new EntityWrapper<ZichanguihaiEntity>();
        if(jieyongshijianstart!=null) ew.ge("jieyongshijian", jieyongshijianstart);
        if(jieyongshijianend!=null) ew.le("jieyongshijian", jieyongshijianend);
        if(guihaishijianstart!=null) ew.ge("guihaishijian", guihaishijianstart);
        if(guihaishijianend!=null) ew.le("guihaishijian", guihaishijianend);

        //查询结果
		PageUtils page = zichanguihaiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zichanguihai), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZichanguihaiEntity zichanguihai){
       	EntityWrapper<ZichanguihaiEntity> ew = new EntityWrapper<ZichanguihaiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zichanguihai, "zichanguihai"));
        return R.ok().put("data", zichanguihaiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZichanguihaiEntity zichanguihai){
        EntityWrapper< ZichanguihaiEntity> ew = new EntityWrapper< ZichanguihaiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zichanguihai, "zichanguihai"));
		ZichanguihaiView zichanguihaiView =  zichanguihaiService.selectView(ew);
		return R.ok("查询资产归还成功").put("data", zichanguihaiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZichanguihaiEntity zichanguihai = zichanguihaiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zichanguihai,deSens);
        return R.ok().put("data", zichanguihai);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZichanguihaiEntity zichanguihai = zichanguihaiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zichanguihai,deSens);
        return R.ok().put("data", zichanguihai);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增资产归还")
    public R save(@RequestBody ZichanguihaiEntity zichanguihai, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zichanguihai);
        zichanguihaiService.insert(zichanguihai);
        return R.ok().put("data",zichanguihai.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增资产归还")
    @RequestMapping("/add")
    public R add(@RequestBody ZichanguihaiEntity zichanguihai, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zichanguihai);
        zichanguihaiService.insert(zichanguihai);
        return R.ok().put("data",zichanguihai.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改资产归还")
    public R update(@RequestBody ZichanguihaiEntity zichanguihai, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zichanguihai);
        //全部更新
        zichanguihaiService.updateById(zichanguihai);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核资产归还")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ZichanguihaiEntity> list = new ArrayList<ZichanguihaiEntity>();
        for(Long id : ids) {
            ZichanguihaiEntity zichanguihai = zichanguihaiService.selectById(id);
            zichanguihai.setSfsh(sfsh);
            zichanguihai.setShhf(shhf);
            list.add(zichanguihai);
        }
        zichanguihaiService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除资产归还")
    public R delete(@RequestBody Long[] ids){
        zichanguihaiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
