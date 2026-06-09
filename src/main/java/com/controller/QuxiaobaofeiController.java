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

import com.entity.QuxiaobaofeiEntity;
import com.entity.view.QuxiaobaofeiView;

import com.service.QuxiaobaofeiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 取消报废
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-29 21:21:53
 */
@RestController
@RequestMapping("/quxiaobaofei")
public class QuxiaobaofeiController {
    @Autowired
    private QuxiaobaofeiService quxiaobaofeiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,QuxiaobaofeiEntity quxiaobaofei,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			quxiaobaofei.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<QuxiaobaofeiEntity> ew = new EntityWrapper<QuxiaobaofeiEntity>();


        //查询结果
		PageUtils page = quxiaobaofeiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, quxiaobaofei), params), params));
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
    public R list(@RequestParam Map<String, Object> params,QuxiaobaofeiEntity quxiaobaofei,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date quxiaoshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date quxiaoshijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<QuxiaobaofeiEntity> ew = new EntityWrapper<QuxiaobaofeiEntity>();
        if(quxiaoshijianstart!=null) ew.ge("quxiaoshijian", quxiaoshijianstart);
        if(quxiaoshijianend!=null) ew.le("quxiaoshijian", quxiaoshijianend);

        //查询结果
		PageUtils page = quxiaobaofeiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, quxiaobaofei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( QuxiaobaofeiEntity quxiaobaofei){
       	EntityWrapper<QuxiaobaofeiEntity> ew = new EntityWrapper<QuxiaobaofeiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( quxiaobaofei, "quxiaobaofei"));
        return R.ok().put("data", quxiaobaofeiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(QuxiaobaofeiEntity quxiaobaofei){
        EntityWrapper< QuxiaobaofeiEntity> ew = new EntityWrapper< QuxiaobaofeiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( quxiaobaofei, "quxiaobaofei"));
		QuxiaobaofeiView quxiaobaofeiView =  quxiaobaofeiService.selectView(ew);
		return R.ok("查询取消报废成功").put("data", quxiaobaofeiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        QuxiaobaofeiEntity quxiaobaofei = quxiaobaofeiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(quxiaobaofei,deSens);
        return R.ok().put("data", quxiaobaofei);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        QuxiaobaofeiEntity quxiaobaofei = quxiaobaofeiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(quxiaobaofei,deSens);
        return R.ok().put("data", quxiaobaofei);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增取消报废")
    public R save(@RequestBody QuxiaobaofeiEntity quxiaobaofei, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(quxiaobaofeiService.selectCount(new EntityWrapper<QuxiaobaofeiEntity>().eq("baofeibianhao", quxiaobaofei.getBaofeibianhao()))>0) {
            return R.error("取消编号已存在");
        }
        //ValidatorUtils.validateEntity(quxiaobaofei);
        quxiaobaofeiService.insert(quxiaobaofei);
        return R.ok().put("data",quxiaobaofei.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增取消报废")
    @RequestMapping("/add")
    public R add(@RequestBody QuxiaobaofeiEntity quxiaobaofei, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(quxiaobaofeiService.selectCount(new EntityWrapper<QuxiaobaofeiEntity>().eq("baofeibianhao", quxiaobaofei.getBaofeibianhao()))>0) {
            return R.error("取消编号已存在");
        }
        //ValidatorUtils.validateEntity(quxiaobaofei);
        quxiaobaofeiService.insert(quxiaobaofei);
        return R.ok().put("data",quxiaobaofei.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改取消报废")
    public R update(@RequestBody QuxiaobaofeiEntity quxiaobaofei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(quxiaobaofei);
        //验证字段唯一性，否则返回错误信息
        if(quxiaobaofeiService.selectCount(new EntityWrapper<QuxiaobaofeiEntity>().ne("id", quxiaobaofei.getId()).eq("baofeibianhao", quxiaobaofei.getBaofeibianhao()))>0) {
            return R.error("取消编号已存在");
        }
        //全部更新
        quxiaobaofeiService.updateById(quxiaobaofei);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核取消报废")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<QuxiaobaofeiEntity> list = new ArrayList<QuxiaobaofeiEntity>();
        for(Long id : ids) {
            QuxiaobaofeiEntity quxiaobaofei = quxiaobaofeiService.selectById(id);
            quxiaobaofei.setSfsh(sfsh);
            quxiaobaofei.setShhf(shhf);
            list.add(quxiaobaofei);
        }
        quxiaobaofeiService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除取消报废")
    public R delete(@RequestBody Long[] ids){
        quxiaobaofeiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
