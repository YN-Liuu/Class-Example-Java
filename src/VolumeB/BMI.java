package VolumeB;

import java.util.Scanner;
//3.为普及健康管理理念，某社区开发了一套BMI（身体质量指数）评估系统。请根据输入的BMI值判断身体状况，并给出健康建议。以下是BMI分类标准：
//BMI < 18：体重不足
//健康建议：增加营养摄入，保证优质蛋白和维生素的补充，适当增重。
//        18 ≤ BMI< 24：正常范围
//健康建议：保持当前饮食和运动习惯，定期监测BMI。
//        24 ≤ BMI <28：超重
//健康建议：控制热量摄入，增加有氧运动，避免高糖高脂食物。
//        28 ≤ BMI <32：肥胖
//健康建议：制定减重计划，咨询医生或营养师，关注慢性病风险。
//BMI ≥ 32：重度肥胖
//健康建议：立即就医，启动专业干预方案，预防并发症。
//要求：
//        (1)从控制台输入一个BMI值（整数）；
//        (2)使用switch语句实现身体状况分类；
//        (3)输出分类结果和对应的健康建议。
public class BMI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入体重：");
        int weight = scanner.nextInt();
        String level,result;
        if(weight<18){
            level = "体重不足";
            result = "增加营养摄入，保证优质蛋白和维生素的补充，适当增重。";
        }else if(weight<24){
            level = "正常范围";
            result = "保持当前饮食和运动习惯,定期检测BMI。";
        }else if(weight<28){
           level = "超重";
           result = "控制热量摄入，增加有氧运动，避免高糖高脂食物。";
        }else if (weight<32){
            level = "肥胖";
            result = "制定减重计划，咨询医生或营养师，关注慢性病风险。";
        }else{
            level = "重度肥胖";
            result = "立即就医，启动专业干预方案，预防并发症。";
        }
        System.out.println("状态："+level);
        System.out.println("健康建议："+result);
    }
}
