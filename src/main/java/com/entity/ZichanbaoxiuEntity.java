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
 * 资产报修
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-29 21:21:52
 */
@TableName("zichanbaoxiu")
@Data
public class ZichanbaoxiuEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ZichanbaoxiuEntity() {
		
	}
	
	public ZichanbaoxiuEntity(T t) {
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
	 * 报修编号
	 */
	private String baoxiubianhao;
	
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
	 * 联系电话
	 */
	private String lianxidianhua;
	
	/**
	 * 报修时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date baoxiushijian;
	
	/**
	 * 情况说明
	 */
	private String qingkuangshuoming;
	
	/**
	 * 是否审核
	 */
	private String sfsh;
	
	/**
	 * 审核回复
	 */
	private String shhf;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
