# 文件上传下载接口文档

## 1. 文件上传接口

### 接口地址
POST /server/file/upload

### 请求参数
| 参数名 | 类型 | 是否必填 | 描述 |
| ------ | ---- | -------- | ---- |
| file | MultipartFile | 是 | 上传的文件 |

### 响应参数
| 参数名 | 类型 | 描述 |
| ------ | ---- | ---- |
| responseCode | Integer | 响应码(200:成功,500:失败) |
| responseMessage | String | 响应消息 |
| responseData | String | 文件访问URL |

### 请求示例
```java
// 示例使用Java的RestTemplate调用
RestTemplate restTemplate = new RestTemplate();
String url = "http://localhost:8761/server/file/upload";

// 上传文件
File file = new File("test.jpg");
MultiValueMap<String, Object> parts = new LinkedMultiValueMap<>();
parts.add("file", new FileSystemResource(file));

HttpHeaders headers = new HttpHeaders();
headers.setContentType(MediaType.MULTIPART_FORM_DATA);
HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(parts, headers);

ResponseEntity<RespJsonData> response = restTemplate.postForEntity(url, requestEntity, RespJsonData.class);
System.out.println("上传结果：" + response.getBody().getResponseData());
```

### 响应示例
```json
{
  "responseCode": 200,
  "responseMessage": "成功",
  "responseData": "http://localhost:8761/server/file/download?fileName=550e8400-e29b-41d4-a716-446655440000.jpg"
}
```

## 2. 文件下载接口

### 接口地址
GET /server/file/download

### 请求参数
| 参数名 | 类型 | 是否必填 | 描述 |
| ------ | ---- | -------- | ---- |
| fileName | String | 是 | 文件名(上传时返回的UUID文件名) |

### 响应参数
| 参数名 | 类型 | 描述 |
| ------ | ---- | ---- |
| Content-Disposition | String | 下载文件的文件名 |
| Content-Type | String | 文件类型 |
| body | byte[] | 文件内容 |

### 请求示例
```java
// 示例使用Java的RestTemplate调用
RestTemplate restTemplate = new RestTemplate();
String url = "http://localhost:8761/server/file/download?fileName=550e8400-e29b-41d4-a716-446655440000.jpg";

ResponseEntity<byte[]> response = restTemplate.getForEntity(url, byte[].class);

// 保存文件到本地
FileUtils.writeByteArrayToFile(new File("download.jpg"), response.getBody());
System.out.println("文件下载成功");
```

### 响应示例
```
HTTP/1.1 200 OK
Content-Type: application/octet-stream
Content-Disposition: attachment; filename="test.jpg"
Content-Length: 12345

[文件内容]
```

## 3. 错误码说明
| 错误码 | 描述 |
| ------ | ---- |
| 200 | 成功 |
| 500 | 失败 |
| 404 | 文件不存在 |