package org.example.compare.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.example.compare.entity.CrawlQueue;
import org.example.compare.mapper.CrawlQueueMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CrawlQueueService {

    private final CrawlQueueMapper queueMapper;

    public CrawlQueueService(CrawlQueueMapper queueMapper) {
        this.queueMapper = queueMapper;
    }

    public void enqueue(String keyword) {
        CrawlQueue existing = queueMapper.selectOne(
                new LambdaQueryWrapper<CrawlQueue>()
                        .eq(CrawlQueue::getKeyword, keyword)
                        .eq(CrawlQueue::getStatus, "pending")
        );
        if (existing == null) {
            CrawlQueue item = new CrawlQueue();
            item.setKeyword(keyword);
            item.setStatus("pending");
            queueMapper.insert(item);
        }
    }

    public void markProcessed(Long id) {
        CrawlQueue item = queueMapper.selectById(id);
        if (item != null) {
            item.setStatus("done");
            item.setProcessedAt(LocalDateTime.now());
            queueMapper.updateById(item);
        }
    }
}
