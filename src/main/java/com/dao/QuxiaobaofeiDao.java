package com.dao;

import com.entity.QuxiaobaofeiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.QuxiaobaofeiVO;
import com.entity.view.QuxiaobaofeiView;


/**
 * 取消报废
 * 
 * @author 
 * @email 
 * @date 2026-03-29 21:21:53
 */
public interface QuxiaobaofeiDao extends BaseMapper<QuxiaobaofeiEntity> {
	
	List<QuxiaobaofeiVO> selectListVO(@Param("ew") Wrapper<QuxiaobaofeiEntity> wrapper);
	
	QuxiaobaofeiVO selectVO(@Param("ew") Wrapper<QuxiaobaofeiEntity> wrapper);
	
	List<QuxiaobaofeiView> selectListView(@Param("ew") Wrapper<QuxiaobaofeiEntity> wrapper);

	List<QuxiaobaofeiView> selectListView(Pagination page,@Param("ew") Wrapper<QuxiaobaofeiEntity> wrapper);

	
	QuxiaobaofeiView selectView(@Param("ew") Wrapper<QuxiaobaofeiEntity> wrapper);
	

}
