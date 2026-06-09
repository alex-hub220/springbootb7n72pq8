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

import com.entity.ChexiaoweixiuEntity;
import com.entity.view.ChexiaoweixiuView;

import com.service.ChexiaoweixiuService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 撤销维修
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-29 21:21:53
 */
@RestController
@RequestMapping("/chexiaoweixiu")
public class ChexiaoweixiuController {
    @Autowired
    private ChexiaoweixiuService chexiaoweixiuService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChexiaoweixiuEntity chexiaoweixiu,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			chexiaoweixiu.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<ChexiaoweixiuEntity> ew = new EntityWrapper<ChexiaoweixiuEntity>();


        //查询结果
		PageUtils page = chexiaoweixiuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chexiaoweixiu), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ChexiaoweixiuEntity chexiaoweixiu,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date chexiaoshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date chexiaoshijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ChexiaoweixiuEntity> ew = new EntityWrapper<ChexiaoweixiuEntity>();
        if(chexiaoshijianstart!=null) ew.ge("chexiaoshijian", chexiaoshijianstart);
        if(chexiaoshijianend!=null) ew.le("chexiaoshijian", chexiaoshijianend);

        //查询结果
		PageUtils page = chexiaoweixiuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chexiaoweixiu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChexiaoweixiuEntity chexiaoweixiu){
       	EntityWrapper<ChexiaoweixiuEntity> ew = new EntityWrapper<ChexiaoweixiuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( chexiaoweixiu, "chexiaoweixiu"));
        return R.ok().put("data", chexiaoweixiuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChexiaoweixiuEntity chexiaoweixiu){
        EntityWrapper< ChexiaoweixiuEntity> ew = new EntityWrapper< ChexiaoweixiuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( chexiaoweixiu, "chexiaoweixiu"));
		ChexiaoweixiuView chexiaoweixiuView =  chexiaoweixiuService.selectView(ew);
		return R.ok("查询撤销维修成功").put("data", chexiaoweixiuView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChexiaoweixiuEntity chexiaoweixiu = chexiaoweixiuService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(chexiaoweixiu,deSens);
        return R.ok().put("data", chexiaoweixiu);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChexiaoweixiuEntity chexiaoweixiu = chexiaoweixiuService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(chexiaoweixiu,deSens);
        return R.ok().put("data", chexiaoweixiu);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增撤销维修")
    public R save(@RequestBody ChexiaoweixiuEntity chexiaoweixiu, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(chexiaoweixiuService.selectCount(new EntityWrapper<ChexiaoweixiuEntity>().eq("baoxiubianhao", chexiaoweixiu.getBaoxiubianhao()))>0) {
            return R.error("撤销编号已存在");
        }
        //ValidatorUtils.validateEntity(chexiaoweixiu);
        chexiaoweixiuService.insert(chexiaoweixiu);
        return R.ok().put("data",chexiaoweixiu.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增撤销维修")
    @RequestMapping("/add")
    public R add(@RequestBody ChexiaoweixiuEntity chexiaoweixiu, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(chexiaoweixiuService.selectCount(new EntityWrapper<ChexiaoweixiuEntity>().eq("baoxiubianhao", chexiaoweixiu.getBaoxiubianhao()))>0) {
            return R.error("撤销编号已存在");
        }
        //ValidatorUtils.validateEntity(chexiaoweixiu);
        chexiaoweixiuService.insert(chexiaoweixiu);
        return R.ok().put("data",chexiaoweixiu.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改撤销维修")
    public R update(@RequestBody ChexiaoweixiuEntity chexiaoweixiu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(chexiaoweixiu);
        //验证字段唯一性，否则返回错误信息
        if(chexiaoweixiuService.selectCount(new EntityWrapper<ChexiaoweixiuEntity>().ne("id", chexiaoweixiu.getId()).eq("baoxiubianhao", chexiaoweixiu.getBaoxiubianhao()))>0) {
            return R.error("撤销编号已存在");
        }
        //全部更新
        chexiaoweixiuService.updateById(chexiaoweixiu);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核撤销维修")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ChexiaoweixiuEntity> list = new ArrayList<ChexiaoweixiuEntity>();
        for(Long id : ids) {
            ChexiaoweixiuEntity chexiaoweixiu = chexiaoweixiuService.selectById(id);
            chexiaoweixiu.setSfsh(sfsh);
            chexiaoweixiu.setShhf(shhf);
            list.add(chexiaoweixiu);
        }
        chexiaoweixiuService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除撤销维修")
    public R delete(@RequestBody Long[] ids){
        chexiaoweixiuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
