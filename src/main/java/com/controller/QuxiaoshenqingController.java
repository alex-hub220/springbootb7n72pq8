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

import com.entity.QuxiaoshenqingEntity;
import com.entity.view.QuxiaoshenqingView;

import com.service.QuxiaoshenqingService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 取消申请
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-29 21:21:52
 */
@RestController
@RequestMapping("/quxiaoshenqing")
public class QuxiaoshenqingController {
    @Autowired
    private QuxiaoshenqingService quxiaoshenqingService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,QuxiaoshenqingEntity quxiaoshenqing,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			quxiaoshenqing.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<QuxiaoshenqingEntity> ew = new EntityWrapper<QuxiaoshenqingEntity>();


        //查询结果
		PageUtils page = quxiaoshenqingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, quxiaoshenqing), params), params));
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
    public R list(@RequestParam Map<String, Object> params,QuxiaoshenqingEntity quxiaoshenqing,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date quxiaoshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date quxiaoshijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<QuxiaoshenqingEntity> ew = new EntityWrapper<QuxiaoshenqingEntity>();
        if(quxiaoshijianstart!=null) ew.ge("quxiaoshijian", quxiaoshijianstart);
        if(quxiaoshijianend!=null) ew.le("quxiaoshijian", quxiaoshijianend);

        //查询结果
		PageUtils page = quxiaoshenqingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, quxiaoshenqing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( QuxiaoshenqingEntity quxiaoshenqing){
       	EntityWrapper<QuxiaoshenqingEntity> ew = new EntityWrapper<QuxiaoshenqingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( quxiaoshenqing, "quxiaoshenqing"));
        return R.ok().put("data", quxiaoshenqingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(QuxiaoshenqingEntity quxiaoshenqing){
        EntityWrapper< QuxiaoshenqingEntity> ew = new EntityWrapper< QuxiaoshenqingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( quxiaoshenqing, "quxiaoshenqing"));
		QuxiaoshenqingView quxiaoshenqingView =  quxiaoshenqingService.selectView(ew);
		return R.ok("查询取消申请成功").put("data", quxiaoshenqingView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        QuxiaoshenqingEntity quxiaoshenqing = quxiaoshenqingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(quxiaoshenqing,deSens);
        return R.ok().put("data", quxiaoshenqing);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        QuxiaoshenqingEntity quxiaoshenqing = quxiaoshenqingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(quxiaoshenqing,deSens);
        return R.ok().put("data", quxiaoshenqing);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增取消申请")
    public R save(@RequestBody QuxiaoshenqingEntity quxiaoshenqing, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(quxiaoshenqingService.selectCount(new EntityWrapper<QuxiaoshenqingEntity>().eq("jieyongbianhao", quxiaoshenqing.getJieyongbianhao()))>0) {
            return R.error("取消编号已存在");
        }
        //ValidatorUtils.validateEntity(quxiaoshenqing);
        quxiaoshenqingService.insert(quxiaoshenqing);
        return R.ok().put("data",quxiaoshenqing.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增取消申请")
    @RequestMapping("/add")
    public R add(@RequestBody QuxiaoshenqingEntity quxiaoshenqing, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(quxiaoshenqingService.selectCount(new EntityWrapper<QuxiaoshenqingEntity>().eq("jieyongbianhao", quxiaoshenqing.getJieyongbianhao()))>0) {
            return R.error("取消编号已存在");
        }
        //ValidatorUtils.validateEntity(quxiaoshenqing);
        quxiaoshenqingService.insert(quxiaoshenqing);
        return R.ok().put("data",quxiaoshenqing.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改取消申请")
    public R update(@RequestBody QuxiaoshenqingEntity quxiaoshenqing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(quxiaoshenqing);
        //验证字段唯一性，否则返回错误信息
        if(quxiaoshenqingService.selectCount(new EntityWrapper<QuxiaoshenqingEntity>().ne("id", quxiaoshenqing.getId()).eq("jieyongbianhao", quxiaoshenqing.getJieyongbianhao()))>0) {
            return R.error("取消编号已存在");
        }
        //全部更新
        quxiaoshenqingService.updateById(quxiaoshenqing);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核取消申请")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<QuxiaoshenqingEntity> list = new ArrayList<QuxiaoshenqingEntity>();
        for(Long id : ids) {
            QuxiaoshenqingEntity quxiaoshenqing = quxiaoshenqingService.selectById(id);
            quxiaoshenqing.setSfsh(sfsh);
            quxiaoshenqing.setShhf(shhf);
            list.add(quxiaoshenqing);
        }
        quxiaoshenqingService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除取消申请")
    public R delete(@RequestBody Long[] ids){
        quxiaoshenqingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
