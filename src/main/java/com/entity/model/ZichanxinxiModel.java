package com.entity.model;

import com.entity.ZichanxinxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 资产信息
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-29 21:21:52
 */
public class ZichanxinxiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 资产名称
	 */
	
	private String zichanmingcheng;
		
	/**
	 * 封面
	 */
	
	private String fengmian;
		
	/**
	 * 资产类别
	 */
	
	private String zichanleibie;
		
	/**
	 * 规格型号
	 */
	
	private String guigexinghao;
		
	/**
	 * 采购金额
	 */
	
	private Double caigoujine;
		
	/**
	 * 采购日期
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date caigouriqi;
		
	/**
	 * 使用年限
	 */
	
	private String shiyongnianxian;
		
	/**
	 * 资产数量
	 */
	
	private Integer zichanshuliang;
		
	/**
	 * 资产状态
	 */
	
	private String zichanzhuangtai;
		
	/**
	 * 存放地点
	 */
	
	private String cunfangdidian;
		
	/**
	 * 资产净值
	 */
	
	private String zichanjingzhi;
		
	/**
	 * 维修次数
	 */
	
	private Integer weixiucishu;
		
	/**
	 * 上次维修日期
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date shangciweixiuriqi;
		
	/**
	 * 相关文档
	 */
	
	private String xiangguanwendang;
		
	/**
	 * 档案记录
	 */
	
	private String danganjilu;
				
	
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
	 * 设置：封面
	 */
	 
	public void setFengmian(String fengmian) {
		this.fengmian = fengmian;
	}
	
	/**
	 * 获取：封面
	 */
	public String getFengmian() {
		return fengmian;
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
	 * 设置：规格型号
	 */
	 
	public void setGuigexinghao(String guigexinghao) {
		this.guigexinghao = guigexinghao;
	}
	
	/**
	 * 获取：规格型号
	 */
	public String getGuigexinghao() {
		return guigexinghao;
	}
				
	
	/**
	 * 设置：采购金额
	 */
	 
	public void setCaigoujine(Double caigoujine) {
		this.caigoujine = caigoujine;
	}
	
	/**
	 * 获取：采购金额
	 */
	public Double getCaigoujine() {
		return caigoujine;
	}
				
	
	/**
	 * 设置：采购日期
	 */
	 
	public void setCaigouriqi(Date caigouriqi) {
		this.caigouriqi = caigouriqi;
	}
	
	/**
	 * 获取：采购日期
	 */
	public Date getCaigouriqi() {
		return caigouriqi;
	}
				
	
	/**
	 * 设置：使用年限
	 */
	 
	public void setShiyongnianxian(String shiyongnianxian) {
		this.shiyongnianxian = shiyongnianxian;
	}
	
	/**
	 * 获取：使用年限
	 */
	public String getShiyongnianxian() {
		return shiyongnianxian;
	}
				
	
	/**
	 * 设置：资产数量
	 */
	 
	public void setZichanshuliang(Integer zichanshuliang) {
		this.zichanshuliang = zichanshuliang;
	}
	
	/**
	 * 获取：资产数量
	 */
	public Integer getZichanshuliang() {
		return zichanshuliang;
	}
				
	
	/**
	 * 设置：资产状态
	 */
	 
	public void setZichanzhuangtai(String zichanzhuangtai) {
		this.zichanzhuangtai = zichanzhuangtai;
	}
	
	/**
	 * 获取：资产状态
	 */
	public String getZichanzhuangtai() {
		return zichanzhuangtai;
	}
				
	
	/**
	 * 设置：存放地点
	 */
	 
	public void setCunfangdidian(String cunfangdidian) {
		this.cunfangdidian = cunfangdidian;
	}
	
	/**
	 * 获取：存放地点
	 */
	public String getCunfangdidian() {
		return cunfangdidian;
	}
				
	
	/**
	 * 设置：资产净值
	 */
	 
	public void setZichanjingzhi(String zichanjingzhi) {
		this.zichanjingzhi = zichanjingzhi;
	}
	
	/**
	 * 获取：资产净值
	 */
	public String getZichanjingzhi() {
		return zichanjingzhi;
	}
				
	
	/**
	 * 设置：维修次数
	 */
	 
	public void setWeixiucishu(Integer weixiucishu) {
		this.weixiucishu = weixiucishu;
	}
	
	/**
	 * 获取：维修次数
	 */
	public Integer getWeixiucishu() {
		return weixiucishu;
	}
				
	
	/**
	 * 设置：上次维修日期
	 */
	 
	public void setShangciweixiuriqi(Date shangciweixiuriqi) {
		this.shangciweixiuriqi = shangciweixiuriqi;
	}
	
	/**
	 * 获取：上次维修日期
	 */
	public Date getShangciweixiuriqi() {
		return shangciweixiuriqi;
	}
				
	
	/**
	 * 设置：相关文档
	 */
	 
	public void setXiangguanwendang(String xiangguanwendang) {
		this.xiangguanwendang = xiangguanwendang;
	}
	
	/**
	 * 获取：相关文档
	 */
	public String getXiangguanwendang() {
		return xiangguanwendang;
	}
				
	
	/**
	 * 设置：档案记录
	 */
	 
	public void setDanganjilu(String danganjilu) {
		this.danganjilu = danganjilu;
	}
	
	/**
	 * 获取：档案记录
	 */
	public String getDanganjilu() {
		return danganjilu;
	}
			
}
