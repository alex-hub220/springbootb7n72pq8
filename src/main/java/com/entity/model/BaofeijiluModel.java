package com.entity.model;

import com.entity.BaofeijiluEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 报废记录
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-29 21:21:53
 */
public class BaofeijiluModel  implements Serializable {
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
	 * 报废日期
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date baofeiriqi;
		
	/**
	 * 报废原因
	 */
	
	private String baofeiyuanyin;
		
	/**
	 * 处置方式
	 */
	
	private String chuzhifangshi;
		
	/**
	 * 记录时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date jilushijian;
				
	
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
	 * 设置：报废日期
	 */
	 
	public void setBaofeiriqi(Date baofeiriqi) {
		this.baofeiriqi = baofeiriqi;
	}
	
	/**
	 * 获取：报废日期
	 */
	public Date getBaofeiriqi() {
		return baofeiriqi;
	}
				
	
	/**
	 * 设置：报废原因
	 */
	 
	public void setBaofeiyuanyin(String baofeiyuanyin) {
		this.baofeiyuanyin = baofeiyuanyin;
	}
	
	/**
	 * 获取：报废原因
	 */
	public String getBaofeiyuanyin() {
		return baofeiyuanyin;
	}
				
	
	/**
	 * 设置：处置方式
	 */
	 
	public void setChuzhifangshi(String chuzhifangshi) {
		this.chuzhifangshi = chuzhifangshi;
	}
	
	/**
	 * 获取：处置方式
	 */
	public String getChuzhifangshi() {
		return chuzhifangshi;
	}
				
	
	/**
	 * 设置：记录时间
	 */
	 
	public void setJilushijian(Date jilushijian) {
		this.jilushijian = jilushijian;
	}
	
	/**
	 * 获取：记录时间
	 */
	public Date getJilushijian() {
		return jilushijian;
	}
			
}
