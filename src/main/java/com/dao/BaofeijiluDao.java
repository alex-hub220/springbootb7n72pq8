package com.dao;

import com.entity.BaofeijiluEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.BaofeijiluVO;
import com.entity.view.BaofeijiluView;


/**
 * 报废记录
 * 
 * @author 
 * @email 
 * @date 2026-03-29 21:21:53
 */
public interface BaofeijiluDao extends BaseMapper<BaofeijiluEntity> {
	
	List<BaofeijiluVO> selectListVO(@Param("ew") Wrapper<BaofeijiluEntity> wrapper);
	
	BaofeijiluVO selectVO(@Param("ew") Wrapper<BaofeijiluEntity> wrapper);
	
	List<BaofeijiluView> selectListView(@Param("ew") Wrapper<BaofeijiluEntity> wrapper);

	List<BaofeijiluView> selectListView(Pagination page,@Param("ew") Wrapper<BaofeijiluEntity> wrapper);

	
	BaofeijiluView selectView(@Param("ew") Wrapper<BaofeijiluEntity> wrapper);
	

}
