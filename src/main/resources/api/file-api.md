# 文件上传下载API接口文档

## 1. 文件上传接口

### 接口地址
POST /server/file/upload

### 请求参数
| 参数名 | 类型 | 描述 | 示例 |
| ------ | ---- | ---- | ---- |
| file | MultipartFile | 上传的文件 | test.txt |

### 响应结果
```json
{
    "responseCode": "200",
    "responseMessage": "成功"
}
```

## 2. 文件下载接口

### 接口地址
GET /server/file/download

### 请求参数
| 参数名 | 类型 | 描述 | 示例 |
| ------ | ---- | ---- | ---- |
| id | Long | 文件id | 1 |

### 响应结果
文件流

## 3. 查询文件信息接口

### 接口地址
GET /server/file/detail

### 请求参数
| 参数名 | 类型 | 描述 | 示例 |
| ------ | ---- | ---- | ---- |
| id | Long | 文件id | 1 |

### 响应结果
```json
{
    "responseCode": "200",
    "responseMessage": "成功",
    "data": {
        "id": 1,
        "fileName": "test.txt",
        "filePath": "D:/upload/test.txt",
        "fileSize": 1024,
        "fileType": "text/plain",
        "fileSuffix": "txt",
        "uploadUserId": 1,
        "uploadTime": "2018-06-20 12:00:00",
        "status": 1,
        "md5": "d41d8cd98f00b204e9800998ecf8427e"
    }
}
```

## 4. 查询所有文件信息接口

### 接口地址
GET /server/file/list

### 请求参数
无

### 响应结果
```json
{
    "responseCode": "200",
    "responseMessage": "成功",
    "data": [
        {
            "id": 1,
            "fileName": "test.txt",
            "filePath": "D:/upload/test.txt",
            "fileSize": 1024,
            "fileType": "text/plain",
            "fileSuffix": "txt",
            "uploadUserId": 1,
            "uploadTime": "2018-06-20 12:00:00",
            "status": 1,
            "md5": "d41d8cd98f00b204e9800998ecf8427e"
        }
    ]
}
```

## 5. 删除文件接口

### 接口地址
POST /server/file/delete

### 请求参数
| 参数名 | 类型 | 描述 | 示例 |
| ------ | ---- | ---- | ---- |
| id | Long | 文件id | 1 |

### 响应结果
```json
{
    "responseCode": "200",
    "responseMessage": "成功"
}
```
