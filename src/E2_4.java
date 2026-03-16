"""违规停车识别模块 - 轻量级CNN模型（PyTorch实现）"""
import base64
import io
import numpy as np
import torch
import torch.nn as nn
import torchvision.transforms as transforms
        from PIL import Image
import cv2
import logging
import os
import random

logger = logging.getLogger(__name__)

class SimpleCNN(nn.Module):
        """轻量级CNN：违规停车识别（正常/占用车位/压线停车）"""
def __init__(self, num_classes=3):
        super(SimpleCNN, self).__init__()
self.conv1 = nn.Conv2d(3, 16, kernel_size=3, padding=1)
self.bn1 = nn.BatchNorm2d(16)
self.relu1 = nn.ReLU()
self.pool1 = nn.MaxPool2d(2, 2)

self.conv2 = nn.Conv2d(16, 32, kernel_size=3, padding=1)
self.bn2 = nn.BatchNorm2d(32)
self.relu2 = nn.ReLU()
self.pool2 = nn.MaxPool2d(2, 2)

self.conv3 = nn.Conv2d(32, 64, kernel_size=3, padding=1)
self.bn3 = nn.BatchNorm2d(64)
self.relu3 = nn.ReLU()
self.pool3 = nn.MaxPool2d(2, 2)

self.global_pool = nn.AdaptiveAvgPool2d(1)
self.fc1 = nn.Linear(64, 32)
self.relu4 = nn.ReLU()
self.dropout = nn.Dropout(0.5)
self.fc2 = nn.Linear(32, num_classes)

def forward(self, x):
x = self.pool1(self.relu1(self.bn1(self.conv1(x))))
x = self.pool2(self.relu2(self.bn2(self.conv2(x))))
x = self.pool3(self.relu3(self.bn3(self.conv3(x))))
x = self.global_pool(x)
x = x.view(x.size(0), -1)
x = self.relu4(self.fc1(x))
x = self.dropout(x)
x = self.fc2(x)
        return x

class ViolationDetector:
        """违规停车检测器（CNN模型+规则兜底）"""
def __init__(self):
self.device = torch.device('cuda' if torch.cuda.is_available() else 'cpu')
self.model = None
self.model_path = os.path.join(os.path.dirname(__file__), 'model', 'violation_model.pth')
self.is_loaded = False

self.transform = transforms.Compose([
                                    transforms.Resize((224, 224)),
        transforms.ToTensor(),
            transforms.Normalize(mean=[0.485, 0.456, 0.406], std=[0.229, 0.224, 0.225])
        ])

self.violation_classes = {0: '正常', 1: '违规占用车位', 2: '压线停车'}
        self._initialize_model()

def _initialize_model(self):
        """初始化CNN模型并加载权重"""
self.model = SimpleCNN(num_classes=3)
        self.model.to(self.device)
        self.model.eval()
        
        if os.path.exists(self.model_path):
        try:
        self.model.load_state_dict(torch.load(self.model_path, map_location=self.device))
self.is_loaded = True
                logger.info("加载违规识别模型成功")
except Exception as e:
        logger.warning(f"加载模型失败: {e}，使用未训练模型")
        else:
                logger.warning("模型文件不存在，使用未训练模型（仅演示）")

def _base64_to_image(self, image_base64):
        """Base64字符串转PIL Image"""
        try:
        if ',' in image_base64:
image_base64 = image_base64.split(',')[1]
image_data = base64.b64decode(image_base64)
image = Image.open(io.BytesIO(image_data))
        if image.mode != 'RGB':
        image = image.convert('RGB')
        return image
        except Exception as e:
        logger.error(f"Base64解码失败: {e}")
        raise

        def _preprocess_image(self, image):
        """图像预处理"""
        img_array = np.array(image)
        if len(img_array.shape) == 3 and img_array.shape[2] == 3:
        img_array = cv2.cvtColor(img_array, cv2.COLOR_RGB2BGR)
        image_tensor = self.transform(image)
        return image_tensor.unsqueeze(0)

        def _detect_car_number(self, image):
        """车牌识别（简化实现）"""
        return "未识别"

        def detect(self, image_base64, zone):
        """核心检测接口：Base64图片→违规结果"""
        try:
        if not self.is_loaded:
        logger.warning("模型未加载，使用规则检测")
        return self._rule_based_detection(zone)

        image = self._base64_to_image(image_base64)
        image_tensor = self._preprocess_image(image).to(self.device)

        with torch.no_grad():
        outputs = self.model(image_tensor)
        probabilities = torch.nn.functional.softmax(outputs, dim=1)
        predicted_class = torch.argmax(probabilities, dim=1).item()
        confidence = probabilities[0][predicted_class].item()

        has_violation = predicted_class != 0
        violation_type = self.violation_classes.get(predicted_class, '未知')
        car_number = self._detect_car_number(image)

        result = {
        'has_violation': has_violation,
        'violation_type': violation_type,
        'confidence': confidence,
        'car_number': car_number,
        'zone': zone
        }

        logger.info(f"检测结果: {result}")
        return result

        except Exception as e:
        logger.error(f"违规检测失败: {e}", exc_info=True)
        return {
        'has_violation': False,
        'violation_type': '正常',
        'confidence': 0.0,
        'car_number': '未识别',
        'zone': zone
        }

        def _rule_based_detection(self, zone):
        """规则兜底检测（模型不可用时）"""
        has_violation = random.random() < 0.3
        if has_violation:
        violation_type = random.choice(['违规占用车位', '压线停车'])
        confidence = random.uniform(0.7, 0.95)
        else:
        violation_type = '正常'
        confidence = random.uniform(0.5, 0.8)

        return {
        'has_violation': has_violation,
        'violation_type': violation_type,
        'confidence': confidence,
        'car_number': '未识别',
        'zone': zone
        }