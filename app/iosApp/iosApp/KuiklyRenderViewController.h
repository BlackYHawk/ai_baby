#import <UIKit/UIKit.h>

NS_ASSUME_NONNULL_BEGIN

/**
 * Kuikly 页面承载容器（UIViewController 粒度）。
 * pageName 对应 Kotlin 侧 @Page("xxx") 注解中的名称。
 */
@interface KuiklyRenderViewController : UIViewController

- (instancetype)initWithPageName:(NSString *)pageName pageData:(nullable NSDictionary *)pageData;

@end

NS_ASSUME_NONNULL_END
