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

import com.entity.ZichanleibieEntity;
import com.entity.view.ZichanleibieView;

import com.service.ZichanleibieService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 资产类别
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-29 21:21:52
 */
@RestController
@RequestMapping("/zichanleibie")
public class ZichanleibieController {
    @Autowired
    private ZichanleibieService zichanleibieService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZichanleibieEntity zichanleibie,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ZichanleibieEntity> ew = new EntityWrapper<ZichanleibieEntity>();


        //查询结果
		PageUtils page = zichanleibieService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zichanleibie), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ZichanleibieEntity zichanleibie,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ZichanleibieEntity> ew = new EntityWrapper<ZichanleibieEntity>();

        //查询结果
		PageUtils page = zichanleibieService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zichanleibie), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZichanleibieEntity zichanleibie){
       	EntityWrapper<ZichanleibieEntity> ew = new EntityWrapper<ZichanleibieEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zichanleibie, "zichanleibie"));
        return R.ok().put("data", zichanleibieService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZichanleibieEntity zichanleibie){
        EntityWrapper< ZichanleibieEntity> ew = new EntityWrapper< ZichanleibieEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zichanleibie, "zichanleibie"));
		ZichanleibieView zichanleibieView =  zichanleibieService.selectView(ew);
		return R.ok("查询资产类别成功").put("data", zichanleibieView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZichanleibieEntity zichanleibie = zichanleibieService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zichanleibie,deSens);
        return R.ok().put("data", zichanleibie);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZichanleibieEntity zichanleibie = zichanleibieService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zichanleibie,deSens);
        return R.ok().put("data", zichanleibie);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增资产类别")
    public R save(@RequestBody ZichanleibieEntity zichanleibie, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(zichanleibieService.selectCount(new EntityWrapper<ZichanleibieEntity>().eq("zichanleibie", zichanleibie.getZichanleibie()))>0) {
            return R.error("资产类别已存在");
        }
        //ValidatorUtils.validateEntity(zichanleibie);
        zichanleibieService.insert(zichanleibie);
        return R.ok().put("data",zichanleibie.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增资产类别")
    @RequestMapping("/add")
    public R add(@RequestBody ZichanleibieEntity zichanleibie, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(zichanleibieService.selectCount(new EntityWrapper<ZichanleibieEntity>().eq("zichanleibie", zichanleibie.getZichanleibie()))>0) {
            return R.error("资产类别已存在");
        }
        //ValidatorUtils.validateEntity(zichanleibie);
        zichanleibieService.insert(zichanleibie);
        return R.ok().put("data",zichanleibie.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改资产类别")
    public R update(@RequestBody ZichanleibieEntity zichanleibie, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zichanleibie);
        //验证字段唯一性，否则返回错误信息
        if(zichanleibieService.selectCount(new EntityWrapper<ZichanleibieEntity>().ne("id", zichanleibie.getId()).eq("zichanleibie", zichanleibie.getZichanleibie()))>0) {
            return R.error("资产类别已存在");
        }
        //全部更新
        zichanleibieService.updateById(zichanleibie);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除资产类别")
    public R delete(@RequestBody Long[] ids){
        zichanleibieService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
