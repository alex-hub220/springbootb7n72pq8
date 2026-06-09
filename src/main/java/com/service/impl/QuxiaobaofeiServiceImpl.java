package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.QuxiaobaofeiDao;
import com.entity.QuxiaobaofeiEntity;
import com.service.QuxiaobaofeiService;
import com.entity.vo.QuxiaobaofeiVO;
import com.entity.view.QuxiaobaofeiView;

@Service("quxiaobaofeiService")
public class QuxiaobaofeiServiceImpl extends ServiceImpl<QuxiaobaofeiDao, QuxiaobaofeiEntity> implements QuxiaobaofeiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<QuxiaobaofeiEntity> page = this.selectPage(
                new Query<QuxiaobaofeiEntity>(params).getPage(),
                new EntityWrapper<QuxiaobaofeiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<QuxiaobaofeiEntity> wrapper) {
		  Page<QuxiaobaofeiView> page =new Query<QuxiaobaofeiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<QuxiaobaofeiVO> selectListVO(Wrapper<QuxiaobaofeiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public QuxiaobaofeiVO selectVO(Wrapper<QuxiaobaofeiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<QuxiaobaofeiView> selectListView(Wrapper<QuxiaobaofeiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public QuxiaobaofeiView selectView(Wrapper<QuxiaobaofeiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
