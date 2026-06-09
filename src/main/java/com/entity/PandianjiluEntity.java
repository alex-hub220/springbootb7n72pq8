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
 * 盘点记录
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-29 21:21:53
 */
@TableName("pandianjilu")
@Data
public class PandianjiluEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public PandianjiluEntity() {
		
	}
	
	public PandianjiluEntity(T t) {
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
	 * 盘点编号
	 */
	private String pandianbianhao;
	
	/**
	 * 资产名称
	 */
	private String zichanmingcheng;
	
	/**
	 * 资产类别
	 */
	private String zichanleibie;
	
	/**
	 * 盘点数量
	 */
	private Integer pandianshuliang;
	
	/**
	 * 资产数量
	 */
	private Integer zichanshuliang;
	
	/**
	 * 盘点差异
	 */
	private String pandianchayi;
	
	/**
	 * 盘点备注
	 */
	private String pandianbeizhu;
	
	/**
	 * 盘点时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date pandianshijian;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
