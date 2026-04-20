package com.yupi.yupicturebacked.api.imagesearch.sub;

import cn.hutool.core.util.StrUtil;
import cn.hutool.core.util.URLUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpStatus;
import cn.hutool.json.JSONUtil;
import com.yupi.yupicturebacked.exception.BusinessException;
import com.yupi.yupicturebacked.exception.ErrorCode;
import lombok.extern.slf4j.Slf4j;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Deprecated
public class GetImagePageUrlApi {

    /**
     * 获取图片页面地址
     *
     * @param imageUrl
     * @return
     */
    public static String getImagePageUrl(String imageUrl) {
        // 1. 准备请求参数
        Map<String, Object> formData = new HashMap<>();
        formData.put("image", imageUrl);
        formData.put("tn", "pc");
        formData.put("from", "pc");
        formData.put("image_source", "PC_UPLOAD_URL");
        formData.put("Acs-Token", "1769836686518_1769916602987_ZfpcDafa42oqr/iLnoKsbhBDmpUF7CTgfFeeLrU9UpUrzrT4Qcfy9/V7kzm6Trg5Fk+8JBcpqfJVHZ2DkiXzTSIjY6QymCuF1bv/4Ol2gsprTcQ1rNsCFeA83D+I3JRSpYk3wfkOFi6BV42UBe2tPh7araGAPIrGTMukWbzWvbZOq0qf3JZqDFRMhqZ89Q/Y/JlJOMmvH9QE+82X/QvhoOlIN9P9xfRiVNcAtXQX8CqyZobprhqxdmO5Gw7B+T8wT91/2IBshVoHvKGiipvSEF1bxIm/A/ndIEkLaMdE1S5BcfLuM7l0A88ReYP705QwNY2X5fgL2+A6lbW/eX9KfXvrHLHy3s3eQoy3kBgjBgJF833ViCD9VxPALCuWLeNGnDPZzLtx7D8ZGRTUOh02GYpwpqe7Fd6HWtbiJrbrsZbZwAAaqklGDxepzWUfQbqrwMjrbrXCZ+vwPoG3IynHoy61XKPRF61uRl9UtCjfvzDb5zQpWSLdvor7S9MQHBD5");
        // 获取当前时间戳
        long uptime = System.currentTimeMillis();
        // 请求地址
        String url = "https://graph.baidu.com/upload?uptime=" + uptime;

        try {
            HttpResponse response = HttpRequest.post(url)
                    .form(formData)
                    // 移除硬编码的token，改用更通用的请求头
                    // .header("Acs-Token", "1769836686518_1769916514744_T54jKYyE36ZA7bdoQ+/hAshdI1s96EhD6z3e0da90aLSttlNEMl8bmd6mhF9f7TOCS++WGkT9VoExvJrCoKyR4ewd55KLAg1irsM2TXNlqD9h1eYId5wYwzUyygxABO7jBxln8Bj161vLha/4e1s5VdENteJMM3z7TizzS0Zq7audFohA68ylAh391Shh5lry/uYZa05WiqZ" +
                    //   "GjwuBLrGLBdy2ZOTotkP6XJLqZet88V8BrlBtA5blGpGNQeqJE/DfWIWsNh6cpTxaKFxOMkjkK58y3djwJg2oMzPFnGpYBLq8YpvhahGtJY5PHnsoSv4qv84FDISVlPzPFcUwzICGjm5Xp1DLEt2Y+XWYgo9lc526/PSOTUQwTfw5LdycAZ9luNKFipuN5DJtma5Ou/Fhx0IG3ioX3sYHSZBwvysRky11+sBJtd5+yoNUVEXKIeyEAls+WjoJ94uyU8Nvc5P8inWNSeDqbt9XWeZyS8a0cKBfx27J67gF2WxSRpdHiQg")
                    .header("Referer", "https://image.baidu.com/")
                    .timeout(5000)
                    .execute();

            // 增加调试日志输出
            log.info("Response status: {}", response.getStatus());
            log.info("Response body: {}", response.body());

            // 判断响应状态
            if (HttpStatus.HTTP_OK != response.getStatus()) {
                throw new BusinessException(ErrorCode.OPERATION_ERROR, "接口调用失败");
            }

            // 解析响应
            String responseBody = response.body();
            Map<String, Object> result = JSONUtil.toBean(responseBody, Map.class);

            // 3. 处理响应结果
            if (result == null || !Integer.valueOf(0).equals(result.get("status"))) {
                throw new BusinessException(ErrorCode.OPERATION_ERROR, "接口调用失败");
            }

            Map<String, Object> data = (Map<String, Object>) result.get("data");
            String rawUrl = (String) data.get("url");
            // 对 URL 进行解码
            String searchResultUrl = URLUtil.decode(rawUrl, StandardCharsets.UTF_8);
            // 如果 URL 为空
            if (searchResultUrl == null) {
                throw new BusinessException(ErrorCode.OPERATION_ERROR, "未返回有效结果");
            }
            return searchResultUrl;
        } catch (Exception e) {
            log.error("搜索失败", e);
            throw new BusinessException(ErrorCode.OPERATION_ERROR, "搜索失败");
        }
    }

    public static void main(String[] args) {
        // 测试以图搜图功能
        String imageUrl = "https://www.codefather.cn/logo.png";
        String result = getImagePageUrl(imageUrl);
        System.out.println("搜索成功，结果 URL：" + result);
    }
}
