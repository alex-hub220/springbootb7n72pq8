package com.entity.model;

import com.entity.WeixiujiluEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 维修记录
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-29 21:21:52
 */
public class WeixiujiluModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 资产编号
	 */
	
	private String zichanbianhao;
		
	/**
	 * 资产名称
	 */
	
	private String zichanmingcheng;
		
	/**
	 * 资产类别
	 */
	
	private String zichanleibie;
		
	/**
	 * 账号
	 */
	
	private String zhanghao;
		
	/**
	 * 姓名
	 */
	
	private String xingming;
		
	/**
	 * 维修时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date weixiushijian;
		
	/**
	 * 情况说明
	 */
	
	private String qingkuangshuoming;
		
	/**
	 * 维修费用
	 */
	
	private Integer weixiufeiyong;
		
	/**
	 * 维修记录
	 */
	
	private String weixiujilu;
		
	/**
	 * 维护建议
	 */
	
	private String weihujianyi;
				
	
	/**
	 * 设置：资产编号
	 */
	 
	public void setZichanbianhao(String zichanbianhao) {
		this.zichanbianhao = zichanbianhao;
	}
	
	/**
	 * 获取：资产编号
	 */
	public String getZichanbianhao() {
		return zichanbianhao;
	}
				
	
	/**
	 * 设置：资产名称
	 */
	 
	public void setZichanmingcheng(String zichanmingcheng) {
		this.zichanmingcheng = zichanmingcheng;
	}
	
	/**
	 * 获取：资产名称
	 */
	public String getZichanmingcheng() {
		return zichanmingcheng;
	}
				
	
	/**
	 * 设置：资产类别
	 */
	 
	public void setZichanleibie(String zichanleibie) {
		this.zichanleibie = zichanleibie;
	}
	
	/**
	 * 获取：资产类别
	 */
	public String getZichanleibie() {
		return zichanleibie;
	}
				
	
	/**
	 * 设置：账号
	 */
	 
	public void setZhanghao(String zhanghao) {
		this.zhanghao = zhanghao;
	}
	
	/**
	 * 获取：账号
	 */
	public String getZhanghao() {
		return zhanghao;
	}
				
	
	/**
	 * 设置：姓名
	 */
	 
	public void setXingming(String xingming) {
		this.xingming = xingming;
	}
	
	/**
	 * 获取：姓名
	 */
	public String getXingming() {
		return xingming;
	}
				
	
	/**
	 * 设置：维修时间
	 */
	 
	public void setWeixiushijian(Date weixiushijian) {
		this.weixiushijian = weixiushijian;
	}
	
	/**
	 * 获取：维修时间
	 */
	public Date getWeixiushijian() {
		return weixiushijian;
	}
				
	
	/**
	 * 设置：情况说明
	 */
	 
	public void setQingkuangshuoming(String qingkuangshuoming) {
		this.qingkuangshuoming = qingkuangshuoming;
	}
	
	/**
	 * 获取：情况说明
	 */
	public String getQingkuangshuoming() {
		return qingkuangshuoming;
	}
				
	
	/**
	 * 设置：维修费用
	 */
	 
	public void setWeixiufeiyong(Integer weixiufeiyong) {
		this.weixiufeiyong = weixiufeiyong;
	}
	
	/**
	 * 获取：维修费用
	 */
	public Integer getWeixiufeiyong() {
		return weixiufeiyong;
	}
				
	
	/**
	 * 设置：维修记录
	 */
	 
	public void setWeixiujilu(String weixiujilu) {
		this.weixiujilu = weixiujilu;
	}
	
	/**
	 * 获取：维修记录
	 */
	public String getWeixiujilu() {
		return weixiujilu;
	}
				
	
	/**
	 * 设置：维护建议
	 */
	 
	public void setWeihujianyi(String weihujianyi) {
		this.weihujianyi = weihujianyi;
	}
	
	/**
	 * 获取：维护建议
	 */
	public String getWeihujianyi() {
		return weihujianyi;
	}
			
}
