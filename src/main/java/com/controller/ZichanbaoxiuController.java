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

import com.entity.ZichanbaoxiuEntity;
import com.entity.view.ZichanbaoxiuView;

import com.service.ZichanbaoxiuService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 资产报修
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-29 21:21:52
 */
@RestController
@RequestMapping("/zichanbaoxiu")
public class ZichanbaoxiuController {
    @Autowired
    private ZichanbaoxiuService zichanbaoxiuService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZichanbaoxiuEntity zichanbaoxiu,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			zichanbaoxiu.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<ZichanbaoxiuEntity> ew = new EntityWrapper<ZichanbaoxiuEntity>();


        //查询结果
		PageUtils page = zichanbaoxiuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zichanbaoxiu), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ZichanbaoxiuEntity zichanbaoxiu,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date baoxiushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date baoxiushijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ZichanbaoxiuEntity> ew = new EntityWrapper<ZichanbaoxiuEntity>();
        if(baoxiushijianstart!=null) ew.ge("baoxiushijian", baoxiushijianstart);
        if(baoxiushijianend!=null) ew.le("baoxiushijian", baoxiushijianend);

        //查询结果
		PageUtils page = zichanbaoxiuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zichanbaoxiu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZichanbaoxiuEntity zichanbaoxiu){
       	EntityWrapper<ZichanbaoxiuEntity> ew = new EntityWrapper<ZichanbaoxiuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zichanbaoxiu, "zichanbaoxiu"));
        return R.ok().put("data", zichanbaoxiuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZichanbaoxiuEntity zichanbaoxiu){
        EntityWrapper< ZichanbaoxiuEntity> ew = new EntityWrapper< ZichanbaoxiuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zichanbaoxiu, "zichanbaoxiu"));
		ZichanbaoxiuView zichanbaoxiuView =  zichanbaoxiuService.selectView(ew);
		return R.ok("查询资产报修成功").put("data", zichanbaoxiuView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZichanbaoxiuEntity zichanbaoxiu = zichanbaoxiuService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zichanbaoxiu,deSens);
        return R.ok().put("data", zichanbaoxiu);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZichanbaoxiuEntity zichanbaoxiu = zichanbaoxiuService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zichanbaoxiu,deSens);
        return R.ok().put("data", zichanbaoxiu);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增资产报修")
    public R save(@RequestBody ZichanbaoxiuEntity zichanbaoxiu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zichanbaoxiu);
        zichanbaoxiuService.insert(zichanbaoxiu);
        return R.ok().put("data",zichanbaoxiu.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增资产报修")
    @RequestMapping("/add")
    public R add(@RequestBody ZichanbaoxiuEntity zichanbaoxiu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zichanbaoxiu);
        zichanbaoxiuService.insert(zichanbaoxiu);
        return R.ok().put("data",zichanbaoxiu.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改资产报修")
    public R update(@RequestBody ZichanbaoxiuEntity zichanbaoxiu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zichanbaoxiu);
        //全部更新
        zichanbaoxiuService.updateById(zichanbaoxiu);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核资产报修")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ZichanbaoxiuEntity> list = new ArrayList<ZichanbaoxiuEntity>();
        for(Long id : ids) {
            ZichanbaoxiuEntity zichanbaoxiu = zichanbaoxiuService.selectById(id);
            zichanbaoxiu.setSfsh(sfsh);
            zichanbaoxiu.setShhf(shhf);
            list.add(zichanbaoxiu);
        }
        zichanbaoxiuService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除资产报修")
    public R delete(@RequestBody Long[] ids){
        zichanbaoxiuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
