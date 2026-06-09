package com.dao;

import com.entity.PandianjiluEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.PandianjiluVO;
import com.entity.view.PandianjiluView;


/**
 * 盘点记录
 * 
 * @author 
 * @email 
 * @date 2026-03-29 21:21:53
 */
public interface PandianjiluDao extends BaseMapper<PandianjiluEntity> {
	
	List<PandianjiluVO> selectListVO(@Param("ew") Wrapper<PandianjiluEntity> wrapper);
	
	PandianjiluVO selectVO(@Param("ew") Wrapper<PandianjiluEntity> wrapper);
	
	List<PandianjiluView> selectListView(@Param("ew") Wrapper<PandianjiluEntity> wrapper);

	List<PandianjiluView> selectListView(Pagination page,@Param("ew") Wrapper<PandianjiluEntity> wrapper);

	
	PandianjiluView selectView(@Param("ew") Wrapper<PandianjiluEntity> wrapper);
	

}
