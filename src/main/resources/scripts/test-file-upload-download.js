// 文件上传下载测试脚本
// 依赖axios库，需要先安装：npm install axios

const axios = require('axios');
const FormData = require('form-data');
const fs = require('fs');

// 测试文件上传
async function testUploadFile() {
    try {
        // 创建FormData对象
        const formData = new FormData();
        // 添加文件
        formData.append('file', fs.createReadStream('test.txt'));

        // 发送POST请求
        const response = await axios.post('http://localhost:8761/server/file/upload', formData, {
            headers: formData.getHeaders()
        });

        // 打印响应结果
        console.log('文件上传成功：');
        console.log(response.data);

        // 返回文件URL用于下载测试
        return response.data.responseData;
    } catch (error) {
        console.error('文件上传失败：');
        console.error(error.response ? error.response.data : error.message);
    }
}

// 测试文件下载
async function testDownloadFile(fileUrl) {
    try {
        // 发送GET请求
        const response = await axios.get(fileUrl, {
            responseType: 'stream'
        });

        // 保存文件
        const writer = fs.createWriteStream('downloaded-test.txt');
        response.data.pipe(writer);

        await new Promise((resolve, reject) => {
            writer.on('finish', resolve);
            writer.on('error', reject);
        });

        console.log('文件下载成功：downloaded-test.txt');
    } catch (error) {
        console.error('文件下载失败：');
        console.error(error.response ? error.response.data : error.message);
    }
}

// 主函数
async function main() {
    // 先上传文件
    const fileUrl = await testUploadFile();
    // 如果上传成功，再下载文件
    if (fileUrl) {
        await testDownloadFile(fileUrl);
    }
}

// 执行测试
main();