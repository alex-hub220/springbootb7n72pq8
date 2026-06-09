package com.dao;

import com.entity.ZichanshiyongEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ZichanshiyongVO;
import com.entity.view.ZichanshiyongView;


/**
 * 资产使用
 * 
 * @author 
 * @email 
 * @date 2026-03-29 21:21:52
 */
public interface ZichanshiyongDao extends BaseMapper<ZichanshiyongEntity> {
	
	List<ZichanshiyongVO> selectListVO(@Param("ew") Wrapper<ZichanshiyongEntity> wrapper);
	
	ZichanshiyongVO selectVO(@Param("ew") Wrapper<ZichanshiyongEntity> wrapper);
	
	List<ZichanshiyongView> selectListView(@Param("ew") Wrapper<ZichanshiyongEntity> wrapper);

	List<ZichanshiyongView> selectListView(Pagination page,@Param("ew") Wrapper<ZichanshiyongEntity> wrapper);

	
	ZichanshiyongView selectView(@Param("ew") Wrapper<ZichanshiyongEntity> wrapper);
	

}
