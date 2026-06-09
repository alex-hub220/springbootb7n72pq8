package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import lombok.*;
import org.springframework.beans.BeanUtils;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 资产信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-29 21:21:52
 */
@TableName("zichanxinxi")
@Data
public class ZichanxinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ZichanxinxiEntity() {
		
	}
	
	public ZichanxinxiEntity(T t) {
		try {
			BeanUtils.copyProperties(t, this);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 资产编号
	 */
	private String zichanbianhao;
	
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
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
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
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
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
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
