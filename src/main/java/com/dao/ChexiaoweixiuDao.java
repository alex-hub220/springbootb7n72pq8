package com.dao;

import com.entity.ChexiaoweixiuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ChexiaoweixiuVO;
import com.entity.view.ChexiaoweixiuView;


/**
 * 撤销维修
 * 
 * @author 
 * @email 
 * @date 2026-03-29 21:21:53
 */
public interface ChexiaoweixiuDao extends BaseMapper<ChexiaoweixiuEntity> {
	
	List<ChexiaoweixiuVO> selectListVO(@Param("ew") Wrapper<ChexiaoweixiuEntity> wrapper);
	
	ChexiaoweixiuVO selectVO(@Param("ew") Wrapper<ChexiaoweixiuEntity> wrapper);
	
	List<ChexiaoweixiuView> selectListView(@Param("ew") Wrapper<ChexiaoweixiuEntity> wrapper);

	List<ChexiaoweixiuView> selectListView(Pagination page,@Param("ew") Wrapper<ChexiaoweixiuEntity> wrapper);

	
	ChexiaoweixiuView selectView(@Param("ew") Wrapper<ChexiaoweixiuEntity> wrapper);
	

}
