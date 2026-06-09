package com.entity.model;

import com.entity.ZichandiaoboEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 资产调拨
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-29 21:21:52
 */
public class ZichandiaoboModel  implements Serializable {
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
	 * 调拨时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date diaoboshijian;
		
	/**
	 * 调拨说明
	 */
	
	private String diaoboshuoming;
		
	/**
	 * 账号
	 */
	
	private String zhanghao;
		
	/**
	 * 姓名
	 */
	
	private String xingming;
		
	/**
	 * 是否审核
	 */
	
	private String sfsh;
		
	/**
	 * 审核回复
	 */
	
	private String shhf;
				
	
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
	 * 设置：调拨时间
	 */
	 
	public void setDiaoboshijian(Date diaoboshijian) {
		this.diaoboshijian = diaoboshijian;
	}
	
	/**
	 * 获取：调拨时间
	 */
	public Date getDiaoboshijian() {
		return diaoboshijian;
	}
				
	
	/**
	 * 设置：调拨说明
	 */
	 
	public void setDiaoboshuoming(String diaoboshuoming) {
		this.diaoboshuoming = diaoboshuoming;
	}
	
	/**
	 * 获取：调拨说明
	 */
	public String getDiaoboshuoming() {
		return diaoboshuoming;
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
	 * 设置：是否审核
	 */
	 
	public void setSfsh(String sfsh) {
		this.sfsh = sfsh;
	}
	
	/**
	 * 获取：是否审核
	 */
	public String getSfsh() {
		return sfsh;
	}
				
	
	/**
	 * 设置：审核回复
	 */
	 
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	
	/**
	 * 获取：审核回复
	 */
	public String getShhf() {
		return shhf;
	}
			
}
