#import "KuiklyRenderComponentExpandHandler.h"
#import <OpenKuiklyIOSRender/KuiklyRenderBridge.h>
#import <UIKit/UIKit.h>

@implementation KuiklyRenderComponentExpandHandler

+ (void)load {
    // 注册自定义实现
    [KuiklyRenderBridge registerComponentExpandHandler:[self new]];
}

/*
 * 自定义实现设置图片（带完成回调和 src 一致性验证）
 * @param loadURL 待加载图片的 url
 * @param imageParams 自定义的图片参数
 * @param complete 图片处理完成后的回调，内置 src 一致性验证
 * @return 是否处理该图片设置，返回 YES 则交给该代理实现，否则 SDK 内部自己处理
 *
 * 使用 NSURLSession 加载网络图片；本地/assets 路径交回 SDK 默认逻辑。
 */
- (BOOL)hr_setImageWithUrl:(nonnull NSString *)loadURL
               imageParams:(nullable NSDictionary *)imageParams
                  complete:(ImageCompletionBlock)completeBlock {
    NSURL *url = [NSURL URLWithString:loadURL];
    if (!url || (![url.scheme.lowercaseString isEqualToString:@"http"] &&
                 ![url.scheme.lowercaseString isEqualToString:@"https"])) {
        // 非 http(s) 的本地资源路径交给 SDK 内部处理
        return NO;
    }

    NSURLSessionDataTask *task = [[NSURLSession sharedSession] dataTaskWithURL:url
                                                              completionHandler:^(NSData *data,
                                                                                  NSURLResponse *response,
                                                                                  NSError *error) {
        UIImage *image = nil;
        if (data && !error) {
            image = [UIImage imageWithData:data];
        }
        if (completeBlock) {
            // 回调传入的是 hr_setImageWithUrl 的参数 url（src 一致性验证依赖它）
            completeBlock(image, error ?: (image ? nil : [NSError errorWithDomain:@"KuiklyImage"
                                                                             code:-1
                                                                         userInfo:@{NSLocalizedDescriptionKey : @"decode image failed"}]),
                          url);
        }
    }];
    [task resume];
    return YES;
}

@end
