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


import com.dao.ZichanshiyongDao;
import com.entity.ZichanshiyongEntity;
import com.service.ZichanshiyongService;
import com.entity.vo.ZichanshiyongVO;
import com.entity.view.ZichanshiyongView;

@Service("zichanshiyongService")
public class ZichanshiyongServiceImpl extends ServiceImpl<ZichanshiyongDao, ZichanshiyongEntity> implements ZichanshiyongService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZichanshiyongEntity> page = this.selectPage(
                new Query<ZichanshiyongEntity>(params).getPage(),
                new EntityWrapper<ZichanshiyongEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZichanshiyongEntity> wrapper) {
		  Page<ZichanshiyongView> page =new Query<ZichanshiyongView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ZichanshiyongVO> selectListVO(Wrapper<ZichanshiyongEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ZichanshiyongVO selectVO(Wrapper<ZichanshiyongEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ZichanshiyongView> selectListView(Wrapper<ZichanshiyongEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZichanshiyongView selectView(Wrapper<ZichanshiyongEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
