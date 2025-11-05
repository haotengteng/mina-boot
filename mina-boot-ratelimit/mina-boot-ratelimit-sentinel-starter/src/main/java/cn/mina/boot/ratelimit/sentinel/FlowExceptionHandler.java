package cn.mina.boot.ratelimit.sentinel;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * sentinel 限流处理接口
 *
 * @author Created by haoteng on 2023/3/17.
 */
@FunctionalInterface
public interface FlowExceptionHandler {

    void process(HttpServletRequest request, HttpServletResponse response);
}
