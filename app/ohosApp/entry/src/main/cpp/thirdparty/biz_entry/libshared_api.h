#ifndef KONAN_LIBSHARED_H
#define KONAN_LIBSHARED_H
#ifdef __cplusplus
extern "C" {
#endif
#ifdef __cplusplus
typedef bool            libshared_KBoolean;
#else
typedef _Bool           libshared_KBoolean;
#endif
typedef unsigned short     libshared_KChar;
typedef signed char        libshared_KByte;
typedef short              libshared_KShort;
typedef int                libshared_KInt;
typedef long long          libshared_KLong;
typedef unsigned char      libshared_KUByte;
typedef unsigned short     libshared_KUShort;
typedef unsigned int       libshared_KUInt;
typedef unsigned long long libshared_KULong;
typedef float              libshared_KFloat;
typedef double             libshared_KDouble;
typedef float __attribute__ ((__vector_size__ (16))) libshared_KVector128;
typedef void*              libshared_KNativePtr;
struct libshared_KType;
typedef struct libshared_KType libshared_KType;

typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlin_Byte;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlin_Short;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlin_Int;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlin_Long;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlin_Float;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlin_Double;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlin_Char;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlin_Boolean;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlin_Unit;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlin_UByte;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlin_UShort;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlin_UInt;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlin_ULong;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_App;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlin_Any;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_auth_WeChatLogin;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_tencent_kuikly_core_pager_Pager;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlin_Function1;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlin_Function0;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_components_PillStyle;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_components_PillStyle_Accent;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_components_PillStyle_OnAccent;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_components_PillStyle_Error;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_components_PillStyle_Success;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_components_PillStyle_Warning;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_components_PillStyle_Info;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_components_TabItem;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_components_TabItem_HOME;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_components_TabItem_BABY;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_components_TabItem_INFO;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_components_TabItem_REMINDERS;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ErrorKind;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ErrorKind_Network;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ErrorKind_Auth;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ErrorKind_NotFound;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ErrorKind_Validation;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ErrorKind_Storage;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ErrorKind_Unknown;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_Article;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlin_collections_List;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ArticleCategory;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ArticleCategory_PREGNANCY_CARE;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ArticleCategory_BABY_FEEDING;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ArticleCategory_HEALTH_SCIENCE;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ArticleCategory_EARLY_EDUCATION;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_BBTRecord;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_Baby;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_tencent_kuikly_core_nvi_serialization_json_JSONObject;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_GrowthRecord;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_Vaccine;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_Checkup;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_FetalMovement;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_CheckupPre;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ForumPost;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ForumReply;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_IntimacyRecord;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_KickRecord;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_OvulationRecord;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_Pregnancy;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_Ultrasound;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_PregnancyPhoto;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_Reminder;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ReminderType;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlin_collections_Map;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ReminderType_CHECKUP;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ReminderType_VACCINE;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ReminderType_CHILD_CHECKUP;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ReminderType_FETAL_MOVEMENT;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_ReminderType_CONTENT;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_User;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_Family;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_FamilyMember;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_modules_BuglyModule;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_modules_DBModule;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_modules_PushModule;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_modules_UserPreferences;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_modules_UserPreferences_UserMode;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_modules_UserPreferences_UserMode_PRECONCEPTION;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_modules_UserPreferences_UserMode_PREGNANCY;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_modules_UserPreferences_UserMode_BABY;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_PregnancyGuest;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_BabyGuest;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_PreconceptionGuest;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_Guest;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_Onboarding;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_Login;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_Register;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_Home;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_Pregnancy;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_KickCounter;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_KickRecords;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_PregnancyPhotos;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_PregnancyPhotoAdd;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_PrenatalAdd;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_PrenatalRecords;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_Preconception;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_Ovulation;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_OvulationAdd;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_BBT;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_BBTAdd;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_Intimacy;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_IntimacyAdd;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_CheckupPre;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_CheckupPreAdd;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_PreconceptionArticles;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_Forum;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_ForumDetail;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_ForumPost;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_BabyGrowth;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_BabyDetail;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_BabyInfoEdit;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_BabyProfile;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_GrowthAdd;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_GrowthDetail;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_GrowthRecords;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_Reminders;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_Settings;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_ProfileInfo;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_Privacy;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_About;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_PrivacyPermissions;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_CheckupList;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_CheckupAdd;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_VaccineList;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_VaccineAdd;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_InfoFeed;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_ArticleDetail;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_navigation_Screen_Agreement;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_pages_HomePage;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_repositories_ArticleRepository;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_repositories_BabyRepository;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_repositories_ForumRepository;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_repositories_KickRepository;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_repositories_PhotoRepository;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_repositories_PreconceptionRepository;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_repositories_PregnancyRepository;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_repositories_ReminderRepository;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_repositories_UserRepository;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_models_AppResult;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_repositories_ArticleRepositoryImpl;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_repositories_BabyRepositoryImpl;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_repositories_StubForumRepository;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_repositories_StubKickRepository;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_repositories_StubPhotoRepository;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_repositories_StubPreconceptionRepository;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_repositories_PregnancyRepositoryImpl;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_repositories_ReminderRepositoryImpl;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_repositories_UserRepositoryImpl;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_screens_home_HomeNavigation;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_theme_AIBabyColors;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_theme_AIBabyShape;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_tencent_kuikly_compose_foundation_shape_RoundedCornerShape;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_theme_AIBabyType;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_tencent_kuikly_compose_ui_text_TextStyle;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_utils_PlatformUtils;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_utils_PlatformUtils_Platform;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_utils_PlatformUtils_Platform_APP;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_utils_PlatformUtils_Platform_MINI_APP;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_utils_PlatformUtils_Platform_WEB;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_utils_PlatformUtils_Platform_UNKNOWN;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_viewmodels_AuthViewModel;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlinx_coroutines_CoroutineScope;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_kotlinx_coroutines_flow_StateFlow;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_viewmodels_BabyViewModel;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_viewmodels_ForumViewModel;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_viewmodels_HomeViewModel;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_viewmodels_KickViewModel;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_viewmodels_PhotoViewModel;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_viewmodels_PreconceptionViewModel;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_viewmodels_PregnancyViewModel;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_viewmodels_ReminderViewModel;
typedef struct {
  libshared_KNativePtr pinned;
} libshared_kref_com_aibaby_viewmodels_SettingsViewModel;


typedef struct {
  /* Service functions. */
  void (*DisposeStablePointer)(libshared_KNativePtr ptr);
  void (*DisposeString)(const char* string);
  libshared_KBoolean (*IsInstance)(libshared_KNativePtr ref, const libshared_KType* type);
  libshared_kref_kotlin_Byte (*createNullableByte)(libshared_KByte);
  libshared_KByte (*getNonNullValueOfByte)(libshared_kref_kotlin_Byte);
  libshared_kref_kotlin_Short (*createNullableShort)(libshared_KShort);
  libshared_KShort (*getNonNullValueOfShort)(libshared_kref_kotlin_Short);
  libshared_kref_kotlin_Int (*createNullableInt)(libshared_KInt);
  libshared_KInt (*getNonNullValueOfInt)(libshared_kref_kotlin_Int);
  libshared_kref_kotlin_Long (*createNullableLong)(libshared_KLong);
  libshared_KLong (*getNonNullValueOfLong)(libshared_kref_kotlin_Long);
  libshared_kref_kotlin_Float (*createNullableFloat)(libshared_KFloat);
  libshared_KFloat (*getNonNullValueOfFloat)(libshared_kref_kotlin_Float);
  libshared_kref_kotlin_Double (*createNullableDouble)(libshared_KDouble);
  libshared_KDouble (*getNonNullValueOfDouble)(libshared_kref_kotlin_Double);
  libshared_kref_kotlin_Char (*createNullableChar)(libshared_KChar);
  libshared_KChar (*getNonNullValueOfChar)(libshared_kref_kotlin_Char);
  libshared_kref_kotlin_Boolean (*createNullableBoolean)(libshared_KBoolean);
  libshared_KBoolean (*getNonNullValueOfBoolean)(libshared_kref_kotlin_Boolean);
  libshared_kref_kotlin_Unit (*createNullableUnit)(void);
  libshared_kref_kotlin_UByte (*createNullableUByte)(libshared_KUByte);
  libshared_KUByte (*getNonNullValueOfUByte)(libshared_kref_kotlin_UByte);
  libshared_kref_kotlin_UShort (*createNullableUShort)(libshared_KUShort);
  libshared_KUShort (*getNonNullValueOfUShort)(libshared_kref_kotlin_UShort);
  libshared_kref_kotlin_UInt (*createNullableUInt)(libshared_KUInt);
  libshared_KUInt (*getNonNullValueOfUInt)(libshared_kref_kotlin_UInt);
  libshared_kref_kotlin_ULong (*createNullableULong)(libshared_KULong);
  libshared_KULong (*getNonNullValueOfULong)(libshared_kref_kotlin_ULong);

  /* User functions. */
  struct {
    struct {
      struct {
        struct {
          struct {
            libshared_KType* (*_type)(void);
            libshared_kref_com_aibaby_App (*_instance)();
            void (*bootstrap)(libshared_kref_com_aibaby_App thiz, libshared_kref_kotlin_Any ctx);
          } App;
          struct {
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_auth_WeChatLogin (*_instance)();
              void (*login)(libshared_kref_com_aibaby_auth_WeChatLogin thiz, libshared_kref_com_tencent_kuikly_core_pager_Pager pager, libshared_kref_kotlin_Function1 onSuccess, libshared_kref_kotlin_Function0 onCancel, libshared_kref_kotlin_Function1 onError);
            } WeChatLogin;
            libshared_KInt (*com_aibaby_auth_WeChatLogin$stableprop_getter)();
          } auth;
          struct {
            struct {
              struct {
                libshared_kref_com_aibaby_components_PillStyle (*get)(); /* enum entry for Accent. */
              } Accent;
              struct {
                libshared_kref_com_aibaby_components_PillStyle (*get)(); /* enum entry for OnAccent. */
              } OnAccent;
              struct {
                libshared_kref_com_aibaby_components_PillStyle (*get)(); /* enum entry for Error. */
              } Error;
              struct {
                libshared_kref_com_aibaby_components_PillStyle (*get)(); /* enum entry for Success. */
              } Success;
              struct {
                libshared_kref_com_aibaby_components_PillStyle (*get)(); /* enum entry for Warning. */
              } Warning;
              struct {
                libshared_kref_com_aibaby_components_PillStyle (*get)(); /* enum entry for Info. */
              } Info;
              libshared_KType* (*_type)(void);
              libshared_KULong (*get_bg)(libshared_kref_com_aibaby_components_PillStyle thiz);
              libshared_KULong (*get_fg)(libshared_kref_com_aibaby_components_PillStyle thiz);
            } PillStyle;
            struct {
              struct {
                libshared_kref_com_aibaby_components_TabItem (*get)(); /* enum entry for HOME. */
              } HOME;
              struct {
                libshared_kref_com_aibaby_components_TabItem (*get)(); /* enum entry for BABY. */
              } BABY;
              struct {
                libshared_kref_com_aibaby_components_TabItem (*get)(); /* enum entry for INFO. */
              } INFO;
              struct {
                libshared_kref_com_aibaby_components_TabItem (*get)(); /* enum entry for REMINDERS. */
              } REMINDERS;
              libshared_KType* (*_type)(void);
              const char* (*get_icon)(libshared_kref_com_aibaby_components_TabItem thiz);
              libshared_KInt (*get_index)(libshared_kref_com_aibaby_components_TabItem thiz);
              const char* (*get_label)(libshared_kref_com_aibaby_components_TabItem thiz);
            } TabItem;
          } components;
          struct {
            struct {
              struct {
                libshared_kref_com_aibaby_models_ErrorKind (*get)(); /* enum entry for Network. */
              } Network;
              struct {
                libshared_kref_com_aibaby_models_ErrorKind (*get)(); /* enum entry for Auth. */
              } Auth;
              struct {
                libshared_kref_com_aibaby_models_ErrorKind (*get)(); /* enum entry for NotFound. */
              } NotFound;
              struct {
                libshared_kref_com_aibaby_models_ErrorKind (*get)(); /* enum entry for Validation. */
              } Validation;
              struct {
                libshared_kref_com_aibaby_models_ErrorKind (*get)(); /* enum entry for Storage. */
              } Storage;
              struct {
                libshared_kref_com_aibaby_models_ErrorKind (*get)(); /* enum entry for Unknown. */
              } Unknown;
              libshared_KType* (*_type)(void);
            } ErrorKind;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_Article (*Article)(const char* id, const char* title, const char* summary, const char* content, const char* coverImageUrl, const char* category, libshared_kref_kotlin_collections_List tags, const char* source, const char* publishedAt, const char* createdAt);
              const char* (*get_category)(libshared_kref_com_aibaby_models_Article thiz);
              const char* (*get_content)(libshared_kref_com_aibaby_models_Article thiz);
              const char* (*get_coverImageUrl)(libshared_kref_com_aibaby_models_Article thiz);
              const char* (*get_createdAt)(libshared_kref_com_aibaby_models_Article thiz);
              const char* (*get_id)(libshared_kref_com_aibaby_models_Article thiz);
              const char* (*get_publishedAt)(libshared_kref_com_aibaby_models_Article thiz);
              const char* (*get_source)(libshared_kref_com_aibaby_models_Article thiz);
              const char* (*get_summary)(libshared_kref_com_aibaby_models_Article thiz);
              libshared_kref_kotlin_collections_List (*get_tags)(libshared_kref_com_aibaby_models_Article thiz);
              const char* (*get_title)(libshared_kref_com_aibaby_models_Article thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_Article thiz);
              const char* (*component10)(libshared_kref_com_aibaby_models_Article thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_Article thiz);
              const char* (*component3)(libshared_kref_com_aibaby_models_Article thiz);
              const char* (*component4)(libshared_kref_com_aibaby_models_Article thiz);
              const char* (*component5)(libshared_kref_com_aibaby_models_Article thiz);
              const char* (*component6)(libshared_kref_com_aibaby_models_Article thiz);
              libshared_kref_kotlin_collections_List (*component7)(libshared_kref_com_aibaby_models_Article thiz);
              const char* (*component8)(libshared_kref_com_aibaby_models_Article thiz);
              const char* (*component9)(libshared_kref_com_aibaby_models_Article thiz);
              libshared_kref_com_aibaby_models_Article (*copy)(libshared_kref_com_aibaby_models_Article thiz, const char* id, const char* title, const char* summary, const char* content, const char* coverImageUrl, const char* category, libshared_kref_kotlin_collections_List tags, const char* source, const char* publishedAt, const char* createdAt);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_Article thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_Article thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_Article thiz);
            } Article;
            struct {
              struct {
                libshared_kref_com_aibaby_models_ArticleCategory (*get)(); /* enum entry for PREGNANCY_CARE. */
              } PREGNANCY_CARE;
              struct {
                libshared_kref_com_aibaby_models_ArticleCategory (*get)(); /* enum entry for BABY_FEEDING. */
              } BABY_FEEDING;
              struct {
                libshared_kref_com_aibaby_models_ArticleCategory (*get)(); /* enum entry for HEALTH_SCIENCE. */
              } HEALTH_SCIENCE;
              struct {
                libshared_kref_com_aibaby_models_ArticleCategory (*get)(); /* enum entry for EARLY_EDUCATION. */
              } EARLY_EDUCATION;
              libshared_KType* (*_type)(void);
              const char* (*get_displayName)(libshared_kref_com_aibaby_models_ArticleCategory thiz);
            } ArticleCategory;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_BBTRecord (*BBTRecord)(const char* id, const char* userId, const char* date, libshared_KFloat temperature, const char* notes);
              const char* (*get_date)(libshared_kref_com_aibaby_models_BBTRecord thiz);
              const char* (*get_id)(libshared_kref_com_aibaby_models_BBTRecord thiz);
              const char* (*get_notes)(libshared_kref_com_aibaby_models_BBTRecord thiz);
              libshared_KFloat (*get_temperature)(libshared_kref_com_aibaby_models_BBTRecord thiz);
              const char* (*get_userId)(libshared_kref_com_aibaby_models_BBTRecord thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_BBTRecord thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_BBTRecord thiz);
              const char* (*component3)(libshared_kref_com_aibaby_models_BBTRecord thiz);
              libshared_KFloat (*component4)(libshared_kref_com_aibaby_models_BBTRecord thiz);
              const char* (*component5)(libshared_kref_com_aibaby_models_BBTRecord thiz);
              libshared_kref_com_aibaby_models_BBTRecord (*copy)(libshared_kref_com_aibaby_models_BBTRecord thiz, const char* id, const char* userId, const char* date, libshared_KFloat temperature, const char* notes);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_BBTRecord thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_BBTRecord thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_BBTRecord thiz);
            } BBTRecord;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_Baby (*Baby)(const char* id, const char* familyId, const char* name, const char* birthDate, const char* gender, const char* avatarUrl, const char* createdAt, const char* updatedAt);
              const char* (*get_age)(libshared_kref_com_aibaby_models_Baby thiz);
              const char* (*get_avatarUrl)(libshared_kref_com_aibaby_models_Baby thiz);
              const char* (*get_birthDate)(libshared_kref_com_aibaby_models_Baby thiz);
              const char* (*get_createdAt)(libshared_kref_com_aibaby_models_Baby thiz);
              const char* (*get_familyId)(libshared_kref_com_aibaby_models_Baby thiz);
              const char* (*get_gender)(libshared_kref_com_aibaby_models_Baby thiz);
              const char* (*get_id)(libshared_kref_com_aibaby_models_Baby thiz);
              const char* (*get_name)(libshared_kref_com_aibaby_models_Baby thiz);
              const char* (*get_updatedAt)(libshared_kref_com_aibaby_models_Baby thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_Baby thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_Baby thiz);
              const char* (*component3)(libshared_kref_com_aibaby_models_Baby thiz);
              const char* (*component4)(libshared_kref_com_aibaby_models_Baby thiz);
              const char* (*component5)(libshared_kref_com_aibaby_models_Baby thiz);
              const char* (*component6)(libshared_kref_com_aibaby_models_Baby thiz);
              const char* (*component7)(libshared_kref_com_aibaby_models_Baby thiz);
              const char* (*component8)(libshared_kref_com_aibaby_models_Baby thiz);
              libshared_kref_com_aibaby_models_Baby (*copy)(libshared_kref_com_aibaby_models_Baby thiz, const char* id, const char* familyId, const char* name, const char* birthDate, const char* gender, const char* avatarUrl, const char* createdAt, const char* updatedAt);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_Baby thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_Baby thiz);
              libshared_kref_com_tencent_kuikly_core_nvi_serialization_json_JSONObject (*toJson)(libshared_kref_com_aibaby_models_Baby thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_Baby thiz);
            } Baby;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_GrowthRecord (*GrowthRecord)(const char* id, const char* babyId, const char* recordDate, libshared_kref_kotlin_Float heightCm, libshared_kref_kotlin_Float weightKg, libshared_kref_kotlin_Float headCircumference, const char* notes, const char* createdAt);
              const char* (*get_babyId)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
              const char* (*get_createdAt)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
              libshared_kref_kotlin_Float (*get_headCircumference)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
              libshared_kref_kotlin_Float (*get_heightCm)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
              const char* (*get_id)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
              const char* (*get_notes)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
              const char* (*get_recordDate)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
              libshared_kref_kotlin_Float (*get_weightKg)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
              const char* (*component3)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
              libshared_kref_kotlin_Float (*component4)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
              libshared_kref_kotlin_Float (*component5)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
              libshared_kref_kotlin_Float (*component6)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
              const char* (*component7)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
              const char* (*component8)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
              libshared_kref_com_aibaby_models_GrowthRecord (*copy)(libshared_kref_com_aibaby_models_GrowthRecord thiz, const char* id, const char* babyId, const char* recordDate, libshared_kref_kotlin_Float heightCm, libshared_kref_kotlin_Float weightKg, libshared_kref_kotlin_Float headCircumference, const char* notes, const char* createdAt);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_GrowthRecord thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
              libshared_kref_com_tencent_kuikly_core_nvi_serialization_json_JSONObject (*toJson)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_GrowthRecord thiz);
            } GrowthRecord;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_Vaccine (*Vaccine)(const char* id, const char* babyId, const char* vaccineName, const char* vaccineDate, libshared_KInt doseNumber, const char* batchNo, const char* hospital, const char* notes, const char* createdAt);
              const char* (*get_babyId)(libshared_kref_com_aibaby_models_Vaccine thiz);
              const char* (*get_batchNo)(libshared_kref_com_aibaby_models_Vaccine thiz);
              const char* (*get_createdAt)(libshared_kref_com_aibaby_models_Vaccine thiz);
              libshared_KInt (*get_doseNumber)(libshared_kref_com_aibaby_models_Vaccine thiz);
              const char* (*get_hospital)(libshared_kref_com_aibaby_models_Vaccine thiz);
              const char* (*get_id)(libshared_kref_com_aibaby_models_Vaccine thiz);
              const char* (*get_notes)(libshared_kref_com_aibaby_models_Vaccine thiz);
              const char* (*get_vaccineDate)(libshared_kref_com_aibaby_models_Vaccine thiz);
              const char* (*get_vaccineName)(libshared_kref_com_aibaby_models_Vaccine thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_Vaccine thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_Vaccine thiz);
              const char* (*component3)(libshared_kref_com_aibaby_models_Vaccine thiz);
              const char* (*component4)(libshared_kref_com_aibaby_models_Vaccine thiz);
              libshared_KInt (*component5)(libshared_kref_com_aibaby_models_Vaccine thiz);
              const char* (*component6)(libshared_kref_com_aibaby_models_Vaccine thiz);
              const char* (*component7)(libshared_kref_com_aibaby_models_Vaccine thiz);
              const char* (*component8)(libshared_kref_com_aibaby_models_Vaccine thiz);
              const char* (*component9)(libshared_kref_com_aibaby_models_Vaccine thiz);
              libshared_kref_com_aibaby_models_Vaccine (*copy)(libshared_kref_com_aibaby_models_Vaccine thiz, const char* id, const char* babyId, const char* vaccineName, const char* vaccineDate, libshared_KInt doseNumber, const char* batchNo, const char* hospital, const char* notes, const char* createdAt);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_Vaccine thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_Vaccine thiz);
              libshared_kref_com_tencent_kuikly_core_nvi_serialization_json_JSONObject (*toJson)(libshared_kref_com_aibaby_models_Vaccine thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_Vaccine thiz);
            } Vaccine;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_Checkup (*Checkup)(const char* id, const char* babyId, const char* checkupDate, libshared_kref_kotlin_Int ageMonths, libshared_kref_kotlin_Float weightKg, libshared_kref_kotlin_Float heightCm, libshared_kref_kotlin_Float headCircumference, const char* developmentStatus, const char* doctorName, const char* hospital, const char* notes, const char* createdAt);
              libshared_kref_kotlin_Int (*get_ageMonths)(libshared_kref_com_aibaby_models_Checkup thiz);
              const char* (*get_babyId)(libshared_kref_com_aibaby_models_Checkup thiz);
              const char* (*get_checkupDate)(libshared_kref_com_aibaby_models_Checkup thiz);
              const char* (*get_createdAt)(libshared_kref_com_aibaby_models_Checkup thiz);
              const char* (*get_developmentStatus)(libshared_kref_com_aibaby_models_Checkup thiz);
              const char* (*get_doctorName)(libshared_kref_com_aibaby_models_Checkup thiz);
              libshared_kref_kotlin_Float (*get_headCircumference)(libshared_kref_com_aibaby_models_Checkup thiz);
              libshared_kref_kotlin_Float (*get_heightCm)(libshared_kref_com_aibaby_models_Checkup thiz);
              const char* (*get_hospital)(libshared_kref_com_aibaby_models_Checkup thiz);
              const char* (*get_id)(libshared_kref_com_aibaby_models_Checkup thiz);
              const char* (*get_notes)(libshared_kref_com_aibaby_models_Checkup thiz);
              libshared_kref_kotlin_Float (*get_weightKg)(libshared_kref_com_aibaby_models_Checkup thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_Checkup thiz);
              const char* (*component10)(libshared_kref_com_aibaby_models_Checkup thiz);
              const char* (*component11)(libshared_kref_com_aibaby_models_Checkup thiz);
              const char* (*component12)(libshared_kref_com_aibaby_models_Checkup thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_Checkup thiz);
              const char* (*component3)(libshared_kref_com_aibaby_models_Checkup thiz);
              libshared_kref_kotlin_Int (*component4)(libshared_kref_com_aibaby_models_Checkup thiz);
              libshared_kref_kotlin_Float (*component5)(libshared_kref_com_aibaby_models_Checkup thiz);
              libshared_kref_kotlin_Float (*component6)(libshared_kref_com_aibaby_models_Checkup thiz);
              libshared_kref_kotlin_Float (*component7)(libshared_kref_com_aibaby_models_Checkup thiz);
              const char* (*component8)(libshared_kref_com_aibaby_models_Checkup thiz);
              const char* (*component9)(libshared_kref_com_aibaby_models_Checkup thiz);
              libshared_kref_com_aibaby_models_Checkup (*copy)(libshared_kref_com_aibaby_models_Checkup thiz, const char* id, const char* babyId, const char* checkupDate, libshared_kref_kotlin_Int ageMonths, libshared_kref_kotlin_Float weightKg, libshared_kref_kotlin_Float heightCm, libshared_kref_kotlin_Float headCircumference, const char* developmentStatus, const char* doctorName, const char* hospital, const char* notes, const char* createdAt);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_Checkup thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_Checkup thiz);
              libshared_kref_com_tencent_kuikly_core_nvi_serialization_json_JSONObject (*toJson)(libshared_kref_com_aibaby_models_Checkup thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_Checkup thiz);
            } Checkup;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_FetalMovement (*FetalMovement)(const char* id, const char* pregnancyId, libshared_KInt count, const char* recordedAt, const char* notes);
              libshared_KInt (*get_count)(libshared_kref_com_aibaby_models_FetalMovement thiz);
              const char* (*get_id)(libshared_kref_com_aibaby_models_FetalMovement thiz);
              const char* (*get_notes)(libshared_kref_com_aibaby_models_FetalMovement thiz);
              const char* (*get_pregnancyId)(libshared_kref_com_aibaby_models_FetalMovement thiz);
              const char* (*get_recordedAt)(libshared_kref_com_aibaby_models_FetalMovement thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_FetalMovement thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_FetalMovement thiz);
              libshared_KInt (*component3)(libshared_kref_com_aibaby_models_FetalMovement thiz);
              const char* (*component4)(libshared_kref_com_aibaby_models_FetalMovement thiz);
              const char* (*component5)(libshared_kref_com_aibaby_models_FetalMovement thiz);
              libshared_kref_com_aibaby_models_FetalMovement (*copy)(libshared_kref_com_aibaby_models_FetalMovement thiz, const char* id, const char* pregnancyId, libshared_KInt count, const char* recordedAt, const char* notes);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_FetalMovement thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_FetalMovement thiz);
              libshared_kref_com_tencent_kuikly_core_nvi_serialization_json_JSONObject (*toJson)(libshared_kref_com_aibaby_models_FetalMovement thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_FetalMovement thiz);
            } FetalMovement;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_CheckupPre (*CheckupPre)(const char* id, const char* userId, const char* checkupDate, const char* title, const char* hospital, const char* result, const char* notes);
              const char* (*get_checkupDate)(libshared_kref_com_aibaby_models_CheckupPre thiz);
              const char* (*get_hospital)(libshared_kref_com_aibaby_models_CheckupPre thiz);
              const char* (*get_id)(libshared_kref_com_aibaby_models_CheckupPre thiz);
              const char* (*get_notes)(libshared_kref_com_aibaby_models_CheckupPre thiz);
              const char* (*get_result)(libshared_kref_com_aibaby_models_CheckupPre thiz);
              const char* (*get_title)(libshared_kref_com_aibaby_models_CheckupPre thiz);
              const char* (*get_userId)(libshared_kref_com_aibaby_models_CheckupPre thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_CheckupPre thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_CheckupPre thiz);
              const char* (*component3)(libshared_kref_com_aibaby_models_CheckupPre thiz);
              const char* (*component4)(libshared_kref_com_aibaby_models_CheckupPre thiz);
              const char* (*component5)(libshared_kref_com_aibaby_models_CheckupPre thiz);
              const char* (*component6)(libshared_kref_com_aibaby_models_CheckupPre thiz);
              const char* (*component7)(libshared_kref_com_aibaby_models_CheckupPre thiz);
              libshared_kref_com_aibaby_models_CheckupPre (*copy)(libshared_kref_com_aibaby_models_CheckupPre thiz, const char* id, const char* userId, const char* checkupDate, const char* title, const char* hospital, const char* result, const char* notes);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_CheckupPre thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_CheckupPre thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_CheckupPre thiz);
            } CheckupPre;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_ForumPost (*ForumPost)(const char* id, const char* authorId, const char* authorName, const char* authorAvatar, const char* title, const char* content, const char* category, libshared_KInt replyCount, libshared_KInt likeCount, const char* createdAt);
              const char* (*get_authorAvatar)(libshared_kref_com_aibaby_models_ForumPost thiz);
              const char* (*get_authorId)(libshared_kref_com_aibaby_models_ForumPost thiz);
              const char* (*get_authorName)(libshared_kref_com_aibaby_models_ForumPost thiz);
              const char* (*get_category)(libshared_kref_com_aibaby_models_ForumPost thiz);
              const char* (*get_content)(libshared_kref_com_aibaby_models_ForumPost thiz);
              const char* (*get_createdAt)(libshared_kref_com_aibaby_models_ForumPost thiz);
              const char* (*get_id)(libshared_kref_com_aibaby_models_ForumPost thiz);
              libshared_KInt (*get_likeCount)(libshared_kref_com_aibaby_models_ForumPost thiz);
              libshared_KInt (*get_replyCount)(libshared_kref_com_aibaby_models_ForumPost thiz);
              const char* (*get_title)(libshared_kref_com_aibaby_models_ForumPost thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_ForumPost thiz);
              const char* (*component10)(libshared_kref_com_aibaby_models_ForumPost thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_ForumPost thiz);
              const char* (*component3)(libshared_kref_com_aibaby_models_ForumPost thiz);
              const char* (*component4)(libshared_kref_com_aibaby_models_ForumPost thiz);
              const char* (*component5)(libshared_kref_com_aibaby_models_ForumPost thiz);
              const char* (*component6)(libshared_kref_com_aibaby_models_ForumPost thiz);
              const char* (*component7)(libshared_kref_com_aibaby_models_ForumPost thiz);
              libshared_KInt (*component8)(libshared_kref_com_aibaby_models_ForumPost thiz);
              libshared_KInt (*component9)(libshared_kref_com_aibaby_models_ForumPost thiz);
              libshared_kref_com_aibaby_models_ForumPost (*copy)(libshared_kref_com_aibaby_models_ForumPost thiz, const char* id, const char* authorId, const char* authorName, const char* authorAvatar, const char* title, const char* content, const char* category, libshared_KInt replyCount, libshared_KInt likeCount, const char* createdAt);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_ForumPost thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_ForumPost thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_ForumPost thiz);
            } ForumPost;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_ForumReply (*ForumReply)(const char* id, const char* postId, const char* authorId, const char* authorName, const char* content, const char* createdAt);
              const char* (*get_authorId)(libshared_kref_com_aibaby_models_ForumReply thiz);
              const char* (*get_authorName)(libshared_kref_com_aibaby_models_ForumReply thiz);
              const char* (*get_content)(libshared_kref_com_aibaby_models_ForumReply thiz);
              const char* (*get_createdAt)(libshared_kref_com_aibaby_models_ForumReply thiz);
              const char* (*get_id)(libshared_kref_com_aibaby_models_ForumReply thiz);
              const char* (*get_postId)(libshared_kref_com_aibaby_models_ForumReply thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_ForumReply thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_ForumReply thiz);
              const char* (*component3)(libshared_kref_com_aibaby_models_ForumReply thiz);
              const char* (*component4)(libshared_kref_com_aibaby_models_ForumReply thiz);
              const char* (*component5)(libshared_kref_com_aibaby_models_ForumReply thiz);
              const char* (*component6)(libshared_kref_com_aibaby_models_ForumReply thiz);
              libshared_kref_com_aibaby_models_ForumReply (*copy)(libshared_kref_com_aibaby_models_ForumReply thiz, const char* id, const char* postId, const char* authorId, const char* authorName, const char* content, const char* createdAt);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_ForumReply thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_ForumReply thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_ForumReply thiz);
            } ForumReply;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_IntimacyRecord (*IntimacyRecord)(const char* id, const char* userId, const char* date, const char* notes);
              const char* (*get_date)(libshared_kref_com_aibaby_models_IntimacyRecord thiz);
              const char* (*get_id)(libshared_kref_com_aibaby_models_IntimacyRecord thiz);
              const char* (*get_notes)(libshared_kref_com_aibaby_models_IntimacyRecord thiz);
              const char* (*get_userId)(libshared_kref_com_aibaby_models_IntimacyRecord thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_IntimacyRecord thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_IntimacyRecord thiz);
              const char* (*component3)(libshared_kref_com_aibaby_models_IntimacyRecord thiz);
              const char* (*component4)(libshared_kref_com_aibaby_models_IntimacyRecord thiz);
              libshared_kref_com_aibaby_models_IntimacyRecord (*copy)(libshared_kref_com_aibaby_models_IntimacyRecord thiz, const char* id, const char* userId, const char* date, const char* notes);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_IntimacyRecord thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_IntimacyRecord thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_IntimacyRecord thiz);
            } IntimacyRecord;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_KickRecord (*KickRecord)(const char* id, const char* pregnancyId, libshared_KInt count, const char* recordedAt, const char* notes);
              libshared_KInt (*get_count)(libshared_kref_com_aibaby_models_KickRecord thiz);
              const char* (*get_id)(libshared_kref_com_aibaby_models_KickRecord thiz);
              const char* (*get_notes)(libshared_kref_com_aibaby_models_KickRecord thiz);
              const char* (*get_pregnancyId)(libshared_kref_com_aibaby_models_KickRecord thiz);
              const char* (*get_recordedAt)(libshared_kref_com_aibaby_models_KickRecord thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_KickRecord thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_KickRecord thiz);
              libshared_KInt (*component3)(libshared_kref_com_aibaby_models_KickRecord thiz);
              const char* (*component4)(libshared_kref_com_aibaby_models_KickRecord thiz);
              const char* (*component5)(libshared_kref_com_aibaby_models_KickRecord thiz);
              libshared_kref_com_aibaby_models_KickRecord (*copy)(libshared_kref_com_aibaby_models_KickRecord thiz, const char* id, const char* pregnancyId, libshared_KInt count, const char* recordedAt, const char* notes);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_KickRecord thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_KickRecord thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_KickRecord thiz);
            } KickRecord;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_OvulationRecord (*OvulationRecord)(const char* id, const char* userId, const char* date, const char* method, const char* result, const char* notes);
              const char* (*get_date)(libshared_kref_com_aibaby_models_OvulationRecord thiz);
              const char* (*get_id)(libshared_kref_com_aibaby_models_OvulationRecord thiz);
              const char* (*get_method)(libshared_kref_com_aibaby_models_OvulationRecord thiz);
              const char* (*get_notes)(libshared_kref_com_aibaby_models_OvulationRecord thiz);
              const char* (*get_result)(libshared_kref_com_aibaby_models_OvulationRecord thiz);
              const char* (*get_userId)(libshared_kref_com_aibaby_models_OvulationRecord thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_OvulationRecord thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_OvulationRecord thiz);
              const char* (*component3)(libshared_kref_com_aibaby_models_OvulationRecord thiz);
              const char* (*component4)(libshared_kref_com_aibaby_models_OvulationRecord thiz);
              const char* (*component5)(libshared_kref_com_aibaby_models_OvulationRecord thiz);
              const char* (*component6)(libshared_kref_com_aibaby_models_OvulationRecord thiz);
              libshared_kref_com_aibaby_models_OvulationRecord (*copy)(libshared_kref_com_aibaby_models_OvulationRecord thiz, const char* id, const char* userId, const char* date, const char* method, const char* result, const char* notes);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_OvulationRecord thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_OvulationRecord thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_OvulationRecord thiz);
            } OvulationRecord;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_Pregnancy (*Pregnancy)(const char* id, const char* familyId, const char* motherName, const char* expectedDueDate, const char* lastPeriodDate, libshared_kref_kotlin_collections_List ultrasounds, libshared_kref_kotlin_collections_List fetalMovements, const char* status, const char* endedAt, const char* createdAt, const char* updatedAt);
              const char* (*get_createdAt)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              const char* (*get_endedAt)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              const char* (*get_expectedDueDate)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              const char* (*get_familyId)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              libshared_kref_kotlin_collections_List (*get_fetalMovements)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              const char* (*get_id)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              const char* (*get_lastPeriodDate)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              const char* (*get_motherName)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              const char* (*get_status)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              libshared_kref_kotlin_collections_List (*get_ultrasounds)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              const char* (*get_updatedAt)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              const char* (*component10)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              const char* (*component11)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              const char* (*component3)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              const char* (*component4)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              const char* (*component5)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              libshared_kref_kotlin_collections_List (*component6)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              libshared_kref_kotlin_collections_List (*component7)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              const char* (*component8)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              const char* (*component9)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              libshared_kref_com_aibaby_models_Pregnancy (*copy)(libshared_kref_com_aibaby_models_Pregnancy thiz, const char* id, const char* familyId, const char* motherName, const char* expectedDueDate, const char* lastPeriodDate, libshared_kref_kotlin_collections_List ultrasounds, libshared_kref_kotlin_collections_List fetalMovements, const char* status, const char* endedAt, const char* createdAt, const char* updatedAt);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_Pregnancy thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_Pregnancy thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_Pregnancy thiz);
            } Pregnancy;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_Ultrasound (*Ultrasound)(const char* id, const char* pregnancyId, const char* date, libshared_KInt gestationalWeek, const char* description, libshared_kref_kotlin_collections_List imageUrls, const char* createdAt);
              const char* (*get_createdAt)(libshared_kref_com_aibaby_models_Ultrasound thiz);
              const char* (*get_date)(libshared_kref_com_aibaby_models_Ultrasound thiz);
              const char* (*get_description)(libshared_kref_com_aibaby_models_Ultrasound thiz);
              libshared_KInt (*get_gestationalWeek)(libshared_kref_com_aibaby_models_Ultrasound thiz);
              const char* (*get_id)(libshared_kref_com_aibaby_models_Ultrasound thiz);
              libshared_kref_kotlin_collections_List (*get_imageUrls)(libshared_kref_com_aibaby_models_Ultrasound thiz);
              const char* (*get_pregnancyId)(libshared_kref_com_aibaby_models_Ultrasound thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_Ultrasound thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_Ultrasound thiz);
              const char* (*component3)(libshared_kref_com_aibaby_models_Ultrasound thiz);
              libshared_KInt (*component4)(libshared_kref_com_aibaby_models_Ultrasound thiz);
              const char* (*component5)(libshared_kref_com_aibaby_models_Ultrasound thiz);
              libshared_kref_kotlin_collections_List (*component6)(libshared_kref_com_aibaby_models_Ultrasound thiz);
              const char* (*component7)(libshared_kref_com_aibaby_models_Ultrasound thiz);
              libshared_kref_com_aibaby_models_Ultrasound (*copy)(libshared_kref_com_aibaby_models_Ultrasound thiz, const char* id, const char* pregnancyId, const char* date, libshared_KInt gestationalWeek, const char* description, libshared_kref_kotlin_collections_List imageUrls, const char* createdAt);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_Ultrasound thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_Ultrasound thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_Ultrasound thiz);
            } Ultrasound;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_PregnancyPhoto (*PregnancyPhoto)(const char* id, const char* pregnancyId, libshared_KInt week, const char* imageUrl, const char* caption, const char* createdAt);
              const char* (*get_caption)(libshared_kref_com_aibaby_models_PregnancyPhoto thiz);
              const char* (*get_createdAt)(libshared_kref_com_aibaby_models_PregnancyPhoto thiz);
              const char* (*get_id)(libshared_kref_com_aibaby_models_PregnancyPhoto thiz);
              const char* (*get_imageUrl)(libshared_kref_com_aibaby_models_PregnancyPhoto thiz);
              const char* (*get_pregnancyId)(libshared_kref_com_aibaby_models_PregnancyPhoto thiz);
              libshared_KInt (*get_week)(libshared_kref_com_aibaby_models_PregnancyPhoto thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_PregnancyPhoto thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_PregnancyPhoto thiz);
              libshared_KInt (*component3)(libshared_kref_com_aibaby_models_PregnancyPhoto thiz);
              const char* (*component4)(libshared_kref_com_aibaby_models_PregnancyPhoto thiz);
              const char* (*component5)(libshared_kref_com_aibaby_models_PregnancyPhoto thiz);
              const char* (*component6)(libshared_kref_com_aibaby_models_PregnancyPhoto thiz);
              libshared_kref_com_aibaby_models_PregnancyPhoto (*copy)(libshared_kref_com_aibaby_models_PregnancyPhoto thiz, const char* id, const char* pregnancyId, libshared_KInt week, const char* imageUrl, const char* caption, const char* createdAt);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_PregnancyPhoto thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_PregnancyPhoto thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_PregnancyPhoto thiz);
            } PregnancyPhoto;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_Reminder (*Reminder)(const char* id, const char* familyId, libshared_kref_com_aibaby_models_ReminderType reminderType, const char* title, const char* scheduledAt, libshared_KBoolean isCompleted, libshared_kref_kotlin_collections_Map metadata, const char* createdAt);
              const char* (*get_createdAt)(libshared_kref_com_aibaby_models_Reminder thiz);
              const char* (*get_familyId)(libshared_kref_com_aibaby_models_Reminder thiz);
              const char* (*get_id)(libshared_kref_com_aibaby_models_Reminder thiz);
              libshared_KBoolean (*get_isCompleted)(libshared_kref_com_aibaby_models_Reminder thiz);
              libshared_kref_kotlin_collections_Map (*get_metadata)(libshared_kref_com_aibaby_models_Reminder thiz);
              libshared_kref_com_aibaby_models_ReminderType (*get_reminderType)(libshared_kref_com_aibaby_models_Reminder thiz);
              const char* (*get_scheduledAt)(libshared_kref_com_aibaby_models_Reminder thiz);
              const char* (*get_title)(libshared_kref_com_aibaby_models_Reminder thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_Reminder thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_Reminder thiz);
              libshared_kref_com_aibaby_models_ReminderType (*component3)(libshared_kref_com_aibaby_models_Reminder thiz);
              const char* (*component4)(libshared_kref_com_aibaby_models_Reminder thiz);
              const char* (*component5)(libshared_kref_com_aibaby_models_Reminder thiz);
              libshared_KBoolean (*component6)(libshared_kref_com_aibaby_models_Reminder thiz);
              libshared_kref_kotlin_collections_Map (*component7)(libshared_kref_com_aibaby_models_Reminder thiz);
              const char* (*component8)(libshared_kref_com_aibaby_models_Reminder thiz);
              libshared_kref_com_aibaby_models_Reminder (*copy)(libshared_kref_com_aibaby_models_Reminder thiz, const char* id, const char* familyId, libshared_kref_com_aibaby_models_ReminderType reminderType, const char* title, const char* scheduledAt, libshared_KBoolean isCompleted, libshared_kref_kotlin_collections_Map metadata, const char* createdAt);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_Reminder thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_Reminder thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_Reminder thiz);
            } Reminder;
            struct {
              struct {
                libshared_kref_com_aibaby_models_ReminderType (*get)(); /* enum entry for CHECKUP. */
              } CHECKUP;
              struct {
                libshared_kref_com_aibaby_models_ReminderType (*get)(); /* enum entry for VACCINE. */
              } VACCINE;
              struct {
                libshared_kref_com_aibaby_models_ReminderType (*get)(); /* enum entry for CHILD_CHECKUP. */
              } CHILD_CHECKUP;
              struct {
                libshared_kref_com_aibaby_models_ReminderType (*get)(); /* enum entry for FETAL_MOVEMENT. */
              } FETAL_MOVEMENT;
              struct {
                libshared_kref_com_aibaby_models_ReminderType (*get)(); /* enum entry for CONTENT. */
              } CONTENT;
              libshared_KType* (*_type)(void);
              const char* (*get_defaultTiming)(libshared_kref_com_aibaby_models_ReminderType thiz);
              const char* (*get_displayName)(libshared_kref_com_aibaby_models_ReminderType thiz);
            } ReminderType;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_User (*User)(const char* id, const char* phone, const char* wechatOpenid, const char* nickname, const char* avatarUrl, const char* familyId);
              const char* (*get_avatarUrl)(libshared_kref_com_aibaby_models_User thiz);
              const char* (*get_familyId)(libshared_kref_com_aibaby_models_User thiz);
              const char* (*get_id)(libshared_kref_com_aibaby_models_User thiz);
              const char* (*get_nickname)(libshared_kref_com_aibaby_models_User thiz);
              const char* (*get_phone)(libshared_kref_com_aibaby_models_User thiz);
              const char* (*get_wechatOpenid)(libshared_kref_com_aibaby_models_User thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_User thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_User thiz);
              const char* (*component3)(libshared_kref_com_aibaby_models_User thiz);
              const char* (*component4)(libshared_kref_com_aibaby_models_User thiz);
              const char* (*component5)(libshared_kref_com_aibaby_models_User thiz);
              const char* (*component6)(libshared_kref_com_aibaby_models_User thiz);
              libshared_kref_com_aibaby_models_User (*copy)(libshared_kref_com_aibaby_models_User thiz, const char* id, const char* phone, const char* wechatOpenid, const char* nickname, const char* avatarUrl, const char* familyId);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_User thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_User thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_User thiz);
            } User;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_Family (*Family)(const char* id, const char* name, libshared_kref_kotlin_collections_List members);
              const char* (*get_id)(libshared_kref_com_aibaby_models_Family thiz);
              libshared_kref_kotlin_collections_List (*get_members)(libshared_kref_com_aibaby_models_Family thiz);
              const char* (*get_name)(libshared_kref_com_aibaby_models_Family thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_Family thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_Family thiz);
              libshared_kref_kotlin_collections_List (*component3)(libshared_kref_com_aibaby_models_Family thiz);
              libshared_kref_com_aibaby_models_Family (*copy)(libshared_kref_com_aibaby_models_Family thiz, const char* id, const char* name, libshared_kref_kotlin_collections_List members);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_Family thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_Family thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_Family thiz);
            } Family;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_FamilyMember (*FamilyMember)(const char* userId, const char* role, const char* nickname, const char* avatarUrl);
              const char* (*get_avatarUrl)(libshared_kref_com_aibaby_models_FamilyMember thiz);
              const char* (*get_nickname)(libshared_kref_com_aibaby_models_FamilyMember thiz);
              const char* (*get_role)(libshared_kref_com_aibaby_models_FamilyMember thiz);
              const char* (*get_userId)(libshared_kref_com_aibaby_models_FamilyMember thiz);
              const char* (*component1)(libshared_kref_com_aibaby_models_FamilyMember thiz);
              const char* (*component2)(libshared_kref_com_aibaby_models_FamilyMember thiz);
              const char* (*component3)(libshared_kref_com_aibaby_models_FamilyMember thiz);
              const char* (*component4)(libshared_kref_com_aibaby_models_FamilyMember thiz);
              libshared_kref_com_aibaby_models_FamilyMember (*copy)(libshared_kref_com_aibaby_models_FamilyMember thiz, const char* userId, const char* role, const char* nickname, const char* avatarUrl);
              libshared_KBoolean (*equals)(libshared_kref_com_aibaby_models_FamilyMember thiz, libshared_kref_kotlin_Any other);
              libshared_KInt (*hashCode)(libshared_kref_com_aibaby_models_FamilyMember thiz);
              const char* (*toString)(libshared_kref_com_aibaby_models_FamilyMember thiz);
            } FamilyMember;
            libshared_KInt (*com_aibaby_models_AppResult$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_AppResult_Error$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_AppResult_Success$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_Article$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_BBTRecord$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_Baby$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_Checkup$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_CheckupPre$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_Family$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_FamilyMember$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_FetalMovement$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_ForumPost$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_ForumReply$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_GrowthRecord$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_IntimacyRecord$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_KickRecord$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_OvulationRecord$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_Pregnancy$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_PregnancyPhoto$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_Reminder$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_Ultrasound$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_User$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_Vaccine$stableprop_getter)();
            libshared_KInt (*com_aibaby_models_AppResult$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_AppResult_Error$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_AppResult_Success$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_Article$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_BBTRecord$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_Baby$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_Checkup$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_CheckupPre$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_Family$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_FamilyMember$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_FetalMovement$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_ForumPost$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_ForumReply$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_GrowthRecord$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_IntimacyRecord$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_KickRecord$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_OvulationRecord$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_Pregnancy$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_PregnancyPhoto$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_Reminder$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_Ultrasound$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_User$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_Vaccine$stableprop_getter_)();
            libshared_KInt (*com_aibaby_models_AppResult$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_AppResult_Error$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_AppResult_Success$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_Article$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_BBTRecord$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_Baby$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_Checkup$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_CheckupPre$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_Family$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_FamilyMember$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_FetalMovement$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_ForumPost$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_ForumReply$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_GrowthRecord$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_IntimacyRecord$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_KickRecord$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_OvulationRecord$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_Pregnancy$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_PregnancyPhoto$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_Reminder$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_Ultrasound$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_User$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_Vaccine$stableprop_getter__)();
            libshared_KInt (*com_aibaby_models_AppResult$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_AppResult_Error$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_AppResult_Success$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_Article$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_BBTRecord$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_Baby$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_Checkup$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_CheckupPre$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_Family$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_FamilyMember$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_FetalMovement$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_ForumPost$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_ForumReply$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_GrowthRecord$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_IntimacyRecord$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_KickRecord$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_OvulationRecord$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_Pregnancy$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_PregnancyPhoto$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_Reminder$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_Ultrasound$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_User$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_Vaccine$stableprop_getter___)();
            libshared_KInt (*com_aibaby_models_AppResult$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_AppResult_Error$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_AppResult_Success$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_Article$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_BBTRecord$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_Baby$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_Checkup$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_CheckupPre$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_Family$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_FamilyMember$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_FetalMovement$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_ForumPost$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_ForumReply$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_GrowthRecord$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_IntimacyRecord$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_KickRecord$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_OvulationRecord$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_Pregnancy$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_PregnancyPhoto$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_Reminder$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_Ultrasound$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_User$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_Vaccine$stableprop_getter____)();
            libshared_KInt (*com_aibaby_models_AppResult$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_AppResult_Error$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_AppResult_Success$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_Article$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_BBTRecord$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_Baby$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_Checkup$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_CheckupPre$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_Family$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_FamilyMember$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_FetalMovement$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_ForumPost$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_ForumReply$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_GrowthRecord$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_IntimacyRecord$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_KickRecord$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_OvulationRecord$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_Pregnancy$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_PregnancyPhoto$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_Reminder$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_Ultrasound$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_User$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_Vaccine$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_models_AppResult$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_AppResult_Error$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_AppResult_Success$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_Article$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_BBTRecord$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_Baby$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_Checkup$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_CheckupPre$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_Family$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_FamilyMember$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_FetalMovement$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_ForumPost$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_ForumReply$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_GrowthRecord$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_IntimacyRecord$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_KickRecord$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_OvulationRecord$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_Pregnancy$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_PregnancyPhoto$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_Reminder$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_Ultrasound$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_User$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_Vaccine$stableprop_getter______)();
            libshared_KInt (*com_aibaby_models_AppResult$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_AppResult_Error$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_AppResult_Success$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_Article$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_BBTRecord$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_Baby$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_Checkup$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_CheckupPre$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_Family$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_FamilyMember$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_FetalMovement$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_ForumPost$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_ForumReply$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_GrowthRecord$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_IntimacyRecord$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_KickRecord$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_OvulationRecord$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_Pregnancy$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_PregnancyPhoto$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_Reminder$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_Ultrasound$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_User$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_Vaccine$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_models_AppResult$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_AppResult_Error$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_AppResult_Success$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_Article$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_BBTRecord$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_Baby$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_Checkup$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_CheckupPre$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_Family$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_FamilyMember$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_FetalMovement$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_ForumPost$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_ForumReply$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_GrowthRecord$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_IntimacyRecord$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_KickRecord$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_OvulationRecord$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_Pregnancy$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_PregnancyPhoto$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_Reminder$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_Ultrasound$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_User$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_Vaccine$stableprop_getter________)();
            libshared_KInt (*com_aibaby_models_AppResult$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_AppResult_Error$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_AppResult_Success$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_Article$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_BBTRecord$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_Baby$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_Checkup$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_CheckupPre$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_Family$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_FamilyMember$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_FetalMovement$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_ForumPost$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_ForumReply$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_GrowthRecord$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_IntimacyRecord$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_KickRecord$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_OvulationRecord$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_Pregnancy$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_PregnancyPhoto$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_Reminder$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_Ultrasound$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_User$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_Vaccine$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_models_AppResult$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_AppResult_Error$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_AppResult_Success$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_Article$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_BBTRecord$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_Baby$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_Checkup$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_CheckupPre$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_Family$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_FamilyMember$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_FetalMovement$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_ForumPost$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_ForumReply$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_GrowthRecord$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_IntimacyRecord$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_KickRecord$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_OvulationRecord$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_Pregnancy$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_PregnancyPhoto$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_Reminder$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_Ultrasound$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_User$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_Vaccine$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_models_AppResult$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_AppResult_Error$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_AppResult_Success$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_Article$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_BBTRecord$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_Baby$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_Checkup$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_CheckupPre$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_Family$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_FamilyMember$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_FetalMovement$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_ForumPost$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_ForumReply$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_GrowthRecord$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_IntimacyRecord$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_KickRecord$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_OvulationRecord$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_Pregnancy$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_PregnancyPhoto$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_Reminder$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_Ultrasound$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_User$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_Vaccine$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_models_AppResult$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_AppResult_Error$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_AppResult_Success$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_Article$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_BBTRecord$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_Baby$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_Checkup$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_CheckupPre$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_Family$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_FamilyMember$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_FetalMovement$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_ForumPost$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_ForumReply$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_GrowthRecord$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_IntimacyRecord$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_KickRecord$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_OvulationRecord$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_Pregnancy$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_PregnancyPhoto$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_Reminder$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_Ultrasound$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_User$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_models_Vaccine$stableprop_getter____________)();
          } models;
          struct {
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_modules_BuglyModule (*_instance)();
              void (*init)(libshared_kref_com_aibaby_modules_BuglyModule thiz, libshared_kref_kotlin_Any ctx, const char* appId);
            } BuglyModule;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_modules_DBModule (*_instance)();
              void (*init)(libshared_kref_com_aibaby_modules_DBModule thiz, libshared_kref_kotlin_Any ctx);
            } DBModule;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_modules_PushModule (*_instance)();
              void (*init)(libshared_kref_com_aibaby_modules_PushModule thiz, libshared_kref_kotlin_Any ctx);
            } PushModule;
            struct {
              struct {
                struct {
                  libshared_kref_com_aibaby_modules_UserPreferences_UserMode (*get)(); /* enum entry for PRECONCEPTION. */
                } PRECONCEPTION;
                struct {
                  libshared_kref_com_aibaby_modules_UserPreferences_UserMode (*get)(); /* enum entry for PREGNANCY. */
                } PREGNANCY;
                struct {
                  libshared_kref_com_aibaby_modules_UserPreferences_UserMode (*get)(); /* enum entry for BABY. */
                } BABY;
                libshared_KType* (*_type)(void);
              } UserMode;
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_modules_UserPreferences (*_instance)();
              void (*clear)(libshared_kref_com_aibaby_modules_UserPreferences thiz, libshared_kref_com_tencent_kuikly_core_pager_Pager pager);
              libshared_kref_com_aibaby_modules_UserPreferences_UserMode (*getUserMode)(libshared_kref_com_aibaby_modules_UserPreferences thiz, libshared_kref_com_tencent_kuikly_core_pager_Pager pager);
              libshared_KBoolean (*isFirstLaunch)(libshared_kref_com_aibaby_modules_UserPreferences thiz, libshared_kref_com_tencent_kuikly_core_pager_Pager pager);
              libshared_KBoolean (*isLoggedIn)(libshared_kref_com_aibaby_modules_UserPreferences thiz, libshared_kref_com_tencent_kuikly_core_pager_Pager pager);
              void (*saveUserMode)(libshared_kref_com_aibaby_modules_UserPreferences thiz, libshared_kref_com_tencent_kuikly_core_pager_Pager pager, libshared_kref_com_aibaby_modules_UserPreferences_UserMode mode);
              void (*setLoggedIn)(libshared_kref_com_aibaby_modules_UserPreferences thiz, libshared_kref_com_tencent_kuikly_core_pager_Pager pager, libshared_KBoolean value);
            } UserPreferences;
            libshared_KInt (*com_aibaby_modules_BuglyModule$stableprop_getter)();
            libshared_KInt (*com_aibaby_modules_DBModule$stableprop_getter)();
            libshared_KInt (*com_aibaby_modules_PushModule$stableprop_getter)();
            libshared_KInt (*com_aibaby_modules_UserPreferences$stableprop_getter)();
            libshared_KInt (*com_aibaby_modules_BuglyModule$stableprop_getter_)();
            libshared_KInt (*com_aibaby_modules_DBModule$stableprop_getter_)();
            libshared_KInt (*com_aibaby_modules_PushModule$stableprop_getter_)();
            libshared_KInt (*com_aibaby_modules_UserPreferences$stableprop_getter_)();
            libshared_KInt (*com_aibaby_modules_BuglyModule$stableprop_getter__)();
            libshared_KInt (*com_aibaby_modules_DBModule$stableprop_getter__)();
            libshared_KInt (*com_aibaby_modules_PushModule$stableprop_getter__)();
            libshared_KInt (*com_aibaby_modules_UserPreferences$stableprop_getter__)();
            libshared_KInt (*com_aibaby_modules_BuglyModule$stableprop_getter___)();
            libshared_KInt (*com_aibaby_modules_DBModule$stableprop_getter___)();
            libshared_KInt (*com_aibaby_modules_PushModule$stableprop_getter___)();
            libshared_KInt (*com_aibaby_modules_UserPreferences$stableprop_getter___)();
          } modules;
          struct {
            struct {
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for PregnancyGuest. */
              } PregnancyGuest;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for BabyGuest. */
              } BabyGuest;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for PreconceptionGuest. */
              } PreconceptionGuest;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for Guest. */
              } Guest;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for Onboarding. */
              } Onboarding;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for Login. */
              } Login;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for Register. */
              } Register;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for Home. */
              } Home;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for Pregnancy. */
              } Pregnancy;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for KickCounter. */
              } KickCounter;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for KickRecords. */
              } KickRecords;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for PregnancyPhotos. */
              } PregnancyPhotos;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for PregnancyPhotoAdd. */
              } PregnancyPhotoAdd;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for PrenatalAdd. */
              } PrenatalAdd;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for PrenatalRecords. */
              } PrenatalRecords;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for Preconception. */
              } Preconception;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for Ovulation. */
              } Ovulation;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for OvulationAdd. */
              } OvulationAdd;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for BBT. */
              } BBT;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for BBTAdd. */
              } BBTAdd;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for Intimacy. */
              } Intimacy;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for IntimacyAdd. */
              } IntimacyAdd;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for CheckupPre. */
              } CheckupPre;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for CheckupPreAdd. */
              } CheckupPreAdd;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for PreconceptionArticles. */
              } PreconceptionArticles;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for Forum. */
              } Forum;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for ForumDetail. */
              } ForumDetail;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for ForumPost. */
              } ForumPost;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for BabyGrowth. */
              } BabyGrowth;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for BabyDetail. */
              } BabyDetail;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for BabyInfoEdit. */
              } BabyInfoEdit;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for BabyProfile. */
              } BabyProfile;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for GrowthAdd. */
              } GrowthAdd;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for GrowthDetail. */
              } GrowthDetail;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for GrowthRecords. */
              } GrowthRecords;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for Reminders. */
              } Reminders;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for Settings. */
              } Settings;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for ProfileInfo. */
              } ProfileInfo;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for Privacy. */
              } Privacy;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for About. */
              } About;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for PrivacyPermissions. */
              } PrivacyPermissions;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for CheckupList. */
              } CheckupList;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for CheckupAdd. */
              } CheckupAdd;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for VaccineList. */
              } VaccineList;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for VaccineAdd. */
              } VaccineAdd;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for InfoFeed. */
              } InfoFeed;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for ArticleDetail. */
              } ArticleDetail;
              struct {
                libshared_kref_com_aibaby_navigation_Screen (*get)(); /* enum entry for Agreement. */
              } Agreement;
              libshared_KType* (*_type)(void);
            } Screen;
          } navigation;
          struct {
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_pages_HomePage (*HomePage)();
              void (*willInit)(libshared_kref_com_aibaby_pages_HomePage thiz);
            } HomePage;
            libshared_KInt (*com_aibaby_pages_HomePage$stableprop_getter)();
          } pages;
          struct {
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_AppResult (*getAllArticles)(libshared_kref_com_aibaby_repositories_ArticleRepository thiz);
              libshared_kref_com_aibaby_models_AppResult (*getArticleById)(libshared_kref_com_aibaby_repositories_ArticleRepository thiz, const char* id);
              libshared_kref_com_aibaby_models_AppResult (*getArticlesByCategory)(libshared_kref_com_aibaby_repositories_ArticleRepository thiz, const char* category);
              libshared_kref_com_aibaby_models_AppResult (*getDailyArticle)(libshared_kref_com_aibaby_repositories_ArticleRepository thiz);
              libshared_kref_com_aibaby_models_AppResult (*save)(libshared_kref_com_aibaby_repositories_ArticleRepository thiz, libshared_kref_com_aibaby_models_Article article);
              libshared_kref_com_aibaby_models_AppResult (*saveAll)(libshared_kref_com_aibaby_repositories_ArticleRepository thiz, libshared_kref_kotlin_collections_List articles);
            } ArticleRepository;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_AppResult (*addCheckup)(libshared_kref_com_aibaby_repositories_BabyRepository thiz, libshared_kref_com_aibaby_models_Checkup checkup);
              libshared_kref_com_aibaby_models_AppResult (*addGrowthRecord)(libshared_kref_com_aibaby_repositories_BabyRepository thiz, libshared_kref_com_aibaby_models_GrowthRecord record);
              libshared_kref_com_aibaby_models_AppResult (*addVaccine)(libshared_kref_com_aibaby_repositories_BabyRepository thiz, libshared_kref_com_aibaby_models_Vaccine vaccine);
              libshared_kref_com_aibaby_models_AppResult (*createBaby)(libshared_kref_com_aibaby_repositories_BabyRepository thiz, libshared_kref_com_aibaby_models_Baby baby);
              libshared_kref_com_aibaby_models_AppResult (*deleteBaby)(libshared_kref_com_aibaby_repositories_BabyRepository thiz, const char* id);
              libshared_kref_com_aibaby_models_AppResult (*getBabies)(libshared_kref_com_aibaby_repositories_BabyRepository thiz, const char* familyId);
              libshared_kref_com_aibaby_models_AppResult (*getBabyById)(libshared_kref_com_aibaby_repositories_BabyRepository thiz, const char* id);
              libshared_kref_com_aibaby_models_AppResult (*getCheckups)(libshared_kref_com_aibaby_repositories_BabyRepository thiz, const char* babyId);
              libshared_kref_com_aibaby_models_AppResult (*getGrowthRecords)(libshared_kref_com_aibaby_repositories_BabyRepository thiz, const char* babyId);
              libshared_kref_com_aibaby_models_AppResult (*getVaccines)(libshared_kref_com_aibaby_repositories_BabyRepository thiz, const char* babyId);
              libshared_kref_com_aibaby_models_AppResult (*updateBaby)(libshared_kref_com_aibaby_repositories_BabyRepository thiz, libshared_kref_com_aibaby_models_Baby baby);
            } BabyRepository;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_AppResult (*createPost)(libshared_kref_com_aibaby_repositories_ForumRepository thiz, libshared_kref_com_aibaby_models_ForumPost post);
              libshared_kref_com_aibaby_models_AppResult (*createReply)(libshared_kref_com_aibaby_repositories_ForumRepository thiz, libshared_kref_com_aibaby_models_ForumReply reply);
              libshared_kref_com_aibaby_models_AppResult (*getAllPosts)(libshared_kref_com_aibaby_repositories_ForumRepository thiz);
              libshared_kref_com_aibaby_models_AppResult (*getPostById)(libshared_kref_com_aibaby_repositories_ForumRepository thiz, const char* id);
              libshared_kref_com_aibaby_models_AppResult (*getPostsByCategory)(libshared_kref_com_aibaby_repositories_ForumRepository thiz, const char* category);
              libshared_kref_com_aibaby_models_AppResult (*getReplies)(libshared_kref_com_aibaby_repositories_ForumRepository thiz, const char* postId);
            } ForumRepository;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_AppResult (*addKickRecord)(libshared_kref_com_aibaby_repositories_KickRepository thiz, libshared_kref_com_aibaby_models_KickRecord record);
              libshared_kref_com_aibaby_models_AppResult (*getKickRecords)(libshared_kref_com_aibaby_repositories_KickRepository thiz, const char* pregnancyId);
              libshared_kref_com_aibaby_models_AppResult (*getTodayKicks)(libshared_kref_com_aibaby_repositories_KickRepository thiz, const char* pregnancyId);
            } KickRepository;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_AppResult (*addPhoto)(libshared_kref_com_aibaby_repositories_PhotoRepository thiz, libshared_kref_com_aibaby_models_PregnancyPhoto photo);
              libshared_kref_com_aibaby_models_AppResult (*deletePhoto)(libshared_kref_com_aibaby_repositories_PhotoRepository thiz, const char* id);
              libshared_kref_com_aibaby_models_AppResult (*getPhotos)(libshared_kref_com_aibaby_repositories_PhotoRepository thiz, const char* pregnancyId);
            } PhotoRepository;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_AppResult (*addBBTRecord)(libshared_kref_com_aibaby_repositories_PreconceptionRepository thiz, libshared_kref_com_aibaby_models_BBTRecord record);
              libshared_kref_com_aibaby_models_AppResult (*addCheckupPreRecord)(libshared_kref_com_aibaby_repositories_PreconceptionRepository thiz, libshared_kref_com_aibaby_models_CheckupPre record);
              libshared_kref_com_aibaby_models_AppResult (*addIntimacyRecord)(libshared_kref_com_aibaby_repositories_PreconceptionRepository thiz, libshared_kref_com_aibaby_models_IntimacyRecord record);
              libshared_kref_com_aibaby_models_AppResult (*addOvulationRecord)(libshared_kref_com_aibaby_repositories_PreconceptionRepository thiz, libshared_kref_com_aibaby_models_OvulationRecord record);
              libshared_kref_com_aibaby_models_AppResult (*getBBTRecords)(libshared_kref_com_aibaby_repositories_PreconceptionRepository thiz, const char* userId);
              libshared_kref_com_aibaby_models_AppResult (*getCheckupPreRecords)(libshared_kref_com_aibaby_repositories_PreconceptionRepository thiz, const char* userId);
              libshared_kref_com_aibaby_models_AppResult (*getIntimacyRecords)(libshared_kref_com_aibaby_repositories_PreconceptionRepository thiz, const char* userId);
              libshared_kref_com_aibaby_models_AppResult (*getOvulationRecords)(libshared_kref_com_aibaby_repositories_PreconceptionRepository thiz, const char* userId);
            } PreconceptionRepository;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_AppResult (*createPregnancy)(libshared_kref_com_aibaby_repositories_PregnancyRepository thiz, libshared_kref_com_aibaby_models_Pregnancy pregnancy);
              libshared_kref_com_aibaby_models_AppResult (*endPregnancy)(libshared_kref_com_aibaby_repositories_PregnancyRepository thiz, const char* id);
              libshared_kref_com_aibaby_models_AppResult (*getActivePregnancy)(libshared_kref_com_aibaby_repositories_PregnancyRepository thiz, const char* familyId);
              libshared_kref_com_aibaby_models_AppResult (*getAllPregnancies)(libshared_kref_com_aibaby_repositories_PregnancyRepository thiz, const char* familyId);
              libshared_kref_com_aibaby_models_AppResult (*updatePregnancy)(libshared_kref_com_aibaby_repositories_PregnancyRepository thiz, libshared_kref_com_aibaby_models_Pregnancy pregnancy);
            } PregnancyRepository;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_AppResult (*addReminder)(libshared_kref_com_aibaby_repositories_ReminderRepository thiz, libshared_kref_com_aibaby_models_Reminder reminder);
              libshared_kref_com_aibaby_models_AppResult (*deleteReminder)(libshared_kref_com_aibaby_repositories_ReminderRepository thiz, const char* id);
              libshared_kref_com_aibaby_models_AppResult (*getReminders)(libshared_kref_com_aibaby_repositories_ReminderRepository thiz, const char* familyId);
              libshared_kref_com_aibaby_models_AppResult (*getUpcomingReminders)(libshared_kref_com_aibaby_repositories_ReminderRepository thiz, const char* familyId);
              libshared_kref_com_aibaby_models_AppResult (*markComplete)(libshared_kref_com_aibaby_repositories_ReminderRepository thiz, const char* id);
            } ReminderRepository;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_repositories_ArticleRepositoryImpl (*ArticleRepositoryImpl)();
              libshared_kref_com_aibaby_models_AppResult (*getAllArticles)(libshared_kref_com_aibaby_repositories_ArticleRepositoryImpl thiz);
              libshared_kref_com_aibaby_models_AppResult (*getArticleById)(libshared_kref_com_aibaby_repositories_ArticleRepositoryImpl thiz, const char* id);
              libshared_kref_com_aibaby_models_AppResult (*getArticlesByCategory)(libshared_kref_com_aibaby_repositories_ArticleRepositoryImpl thiz, const char* category);
              libshared_kref_com_aibaby_models_AppResult (*getDailyArticle)(libshared_kref_com_aibaby_repositories_ArticleRepositoryImpl thiz);
              libshared_kref_com_aibaby_models_AppResult (*save)(libshared_kref_com_aibaby_repositories_ArticleRepositoryImpl thiz, libshared_kref_com_aibaby_models_Article article);
              libshared_kref_com_aibaby_models_AppResult (*saveAll)(libshared_kref_com_aibaby_repositories_ArticleRepositoryImpl thiz, libshared_kref_kotlin_collections_List articles);
            } ArticleRepositoryImpl;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_repositories_BabyRepositoryImpl (*BabyRepositoryImpl)();
              libshared_kref_com_aibaby_models_AppResult (*addCheckup)(libshared_kref_com_aibaby_repositories_BabyRepositoryImpl thiz, libshared_kref_com_aibaby_models_Checkup checkup);
              libshared_kref_com_aibaby_models_AppResult (*addGrowthRecord)(libshared_kref_com_aibaby_repositories_BabyRepositoryImpl thiz, libshared_kref_com_aibaby_models_GrowthRecord record);
              libshared_kref_com_aibaby_models_AppResult (*addVaccine)(libshared_kref_com_aibaby_repositories_BabyRepositoryImpl thiz, libshared_kref_com_aibaby_models_Vaccine vaccine);
              libshared_kref_com_aibaby_models_AppResult (*createBaby)(libshared_kref_com_aibaby_repositories_BabyRepositoryImpl thiz, libshared_kref_com_aibaby_models_Baby baby);
              libshared_kref_com_aibaby_models_AppResult (*deleteBaby)(libshared_kref_com_aibaby_repositories_BabyRepositoryImpl thiz, const char* id);
              libshared_kref_com_aibaby_models_AppResult (*getBabies)(libshared_kref_com_aibaby_repositories_BabyRepositoryImpl thiz, const char* familyId);
              libshared_kref_com_aibaby_models_AppResult (*getBabyById)(libshared_kref_com_aibaby_repositories_BabyRepositoryImpl thiz, const char* id);
              libshared_kref_com_aibaby_models_AppResult (*getCheckups)(libshared_kref_com_aibaby_repositories_BabyRepositoryImpl thiz, const char* babyId);
              libshared_kref_com_aibaby_models_AppResult (*getGrowthRecords)(libshared_kref_com_aibaby_repositories_BabyRepositoryImpl thiz, const char* babyId);
              libshared_kref_com_aibaby_models_AppResult (*getVaccines)(libshared_kref_com_aibaby_repositories_BabyRepositoryImpl thiz, const char* babyId);
              libshared_kref_com_aibaby_models_AppResult (*updateBaby)(libshared_kref_com_aibaby_repositories_BabyRepositoryImpl thiz, libshared_kref_com_aibaby_models_Baby baby);
            } BabyRepositoryImpl;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_repositories_StubForumRepository (*StubForumRepository)();
              libshared_kref_com_aibaby_models_AppResult (*createPost)(libshared_kref_com_aibaby_repositories_StubForumRepository thiz, libshared_kref_com_aibaby_models_ForumPost post);
              libshared_kref_com_aibaby_models_AppResult (*createReply)(libshared_kref_com_aibaby_repositories_StubForumRepository thiz, libshared_kref_com_aibaby_models_ForumReply reply);
              libshared_kref_com_aibaby_models_AppResult (*getAllPosts)(libshared_kref_com_aibaby_repositories_StubForumRepository thiz);
              libshared_kref_com_aibaby_models_AppResult (*getPostById)(libshared_kref_com_aibaby_repositories_StubForumRepository thiz, const char* id);
              libshared_kref_com_aibaby_models_AppResult (*getPostsByCategory)(libshared_kref_com_aibaby_repositories_StubForumRepository thiz, const char* category);
              libshared_kref_com_aibaby_models_AppResult (*getReplies)(libshared_kref_com_aibaby_repositories_StubForumRepository thiz, const char* postId);
            } StubForumRepository;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_repositories_StubKickRepository (*StubKickRepository)();
              libshared_kref_com_aibaby_models_AppResult (*addKickRecord)(libshared_kref_com_aibaby_repositories_StubKickRepository thiz, libshared_kref_com_aibaby_models_KickRecord record);
              libshared_kref_com_aibaby_models_AppResult (*getKickRecords)(libshared_kref_com_aibaby_repositories_StubKickRepository thiz, const char* pregnancyId);
              libshared_kref_com_aibaby_models_AppResult (*getTodayKicks)(libshared_kref_com_aibaby_repositories_StubKickRepository thiz, const char* pregnancyId);
            } StubKickRepository;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_repositories_StubPhotoRepository (*StubPhotoRepository)();
              libshared_kref_com_aibaby_models_AppResult (*addPhoto)(libshared_kref_com_aibaby_repositories_StubPhotoRepository thiz, libshared_kref_com_aibaby_models_PregnancyPhoto photo);
              libshared_kref_com_aibaby_models_AppResult (*deletePhoto)(libshared_kref_com_aibaby_repositories_StubPhotoRepository thiz, const char* id);
              libshared_kref_com_aibaby_models_AppResult (*getPhotos)(libshared_kref_com_aibaby_repositories_StubPhotoRepository thiz, const char* pregnancyId);
            } StubPhotoRepository;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_repositories_StubPreconceptionRepository (*StubPreconceptionRepository)();
              libshared_kref_com_aibaby_models_AppResult (*addBBTRecord)(libshared_kref_com_aibaby_repositories_StubPreconceptionRepository thiz, libshared_kref_com_aibaby_models_BBTRecord record);
              libshared_kref_com_aibaby_models_AppResult (*addCheckupPreRecord)(libshared_kref_com_aibaby_repositories_StubPreconceptionRepository thiz, libshared_kref_com_aibaby_models_CheckupPre record);
              libshared_kref_com_aibaby_models_AppResult (*addIntimacyRecord)(libshared_kref_com_aibaby_repositories_StubPreconceptionRepository thiz, libshared_kref_com_aibaby_models_IntimacyRecord record);
              libshared_kref_com_aibaby_models_AppResult (*addOvulationRecord)(libshared_kref_com_aibaby_repositories_StubPreconceptionRepository thiz, libshared_kref_com_aibaby_models_OvulationRecord record);
              libshared_kref_com_aibaby_models_AppResult (*getBBTRecords)(libshared_kref_com_aibaby_repositories_StubPreconceptionRepository thiz, const char* userId);
              libshared_kref_com_aibaby_models_AppResult (*getCheckupPreRecords)(libshared_kref_com_aibaby_repositories_StubPreconceptionRepository thiz, const char* userId);
              libshared_kref_com_aibaby_models_AppResult (*getIntimacyRecords)(libshared_kref_com_aibaby_repositories_StubPreconceptionRepository thiz, const char* userId);
              libshared_kref_com_aibaby_models_AppResult (*getOvulationRecords)(libshared_kref_com_aibaby_repositories_StubPreconceptionRepository thiz, const char* userId);
            } StubPreconceptionRepository;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_repositories_PregnancyRepositoryImpl (*PregnancyRepositoryImpl)();
              libshared_kref_com_aibaby_models_AppResult (*createPregnancy)(libshared_kref_com_aibaby_repositories_PregnancyRepositoryImpl thiz, libshared_kref_com_aibaby_models_Pregnancy pregnancy);
              libshared_kref_com_aibaby_models_AppResult (*endPregnancy)(libshared_kref_com_aibaby_repositories_PregnancyRepositoryImpl thiz, const char* id);
              libshared_kref_com_aibaby_models_AppResult (*getActivePregnancy)(libshared_kref_com_aibaby_repositories_PregnancyRepositoryImpl thiz, const char* familyId);
              libshared_kref_com_aibaby_models_AppResult (*getAllPregnancies)(libshared_kref_com_aibaby_repositories_PregnancyRepositoryImpl thiz, const char* familyId);
              libshared_kref_com_aibaby_models_AppResult (*updatePregnancy)(libshared_kref_com_aibaby_repositories_PregnancyRepositoryImpl thiz, libshared_kref_com_aibaby_models_Pregnancy pregnancy);
            } PregnancyRepositoryImpl;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_repositories_ReminderRepositoryImpl (*ReminderRepositoryImpl)();
              libshared_kref_com_aibaby_models_AppResult (*addReminder)(libshared_kref_com_aibaby_repositories_ReminderRepositoryImpl thiz, libshared_kref_com_aibaby_models_Reminder reminder);
              libshared_kref_com_aibaby_models_AppResult (*deleteReminder)(libshared_kref_com_aibaby_repositories_ReminderRepositoryImpl thiz, const char* id);
              libshared_kref_com_aibaby_models_AppResult (*getReminders)(libshared_kref_com_aibaby_repositories_ReminderRepositoryImpl thiz, const char* familyId);
              libshared_kref_com_aibaby_models_AppResult (*getUpcomingReminders)(libshared_kref_com_aibaby_repositories_ReminderRepositoryImpl thiz, const char* familyId);
              libshared_kref_com_aibaby_models_AppResult (*markComplete)(libshared_kref_com_aibaby_repositories_ReminderRepositoryImpl thiz, const char* id);
            } ReminderRepositoryImpl;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_repositories_UserRepositoryImpl (*UserRepositoryImpl)();
              libshared_kref_com_aibaby_models_AppResult (*getCurrentUser)(libshared_kref_com_aibaby_repositories_UserRepositoryImpl thiz);
              libshared_kref_com_aibaby_models_AppResult (*getFamily)(libshared_kref_com_aibaby_repositories_UserRepositoryImpl thiz, const char* familyId);
              libshared_kref_com_aibaby_models_AppResult (*login)(libshared_kref_com_aibaby_repositories_UserRepositoryImpl thiz, const char* phone, const char* code);
              libshared_kref_com_aibaby_models_AppResult (*logout)(libshared_kref_com_aibaby_repositories_UserRepositoryImpl thiz);
              libshared_kref_com_aibaby_models_AppResult (*register_)(libshared_kref_com_aibaby_repositories_UserRepositoryImpl thiz, const char* phone, const char* code);
              libshared_kref_com_aibaby_models_AppResult (*sendVerificationCode)(libshared_kref_com_aibaby_repositories_UserRepositoryImpl thiz, const char* phone);
              libshared_kref_com_aibaby_models_AppResult (*updateProfile)(libshared_kref_com_aibaby_repositories_UserRepositoryImpl thiz, libshared_kref_com_aibaby_models_User user);
            } UserRepositoryImpl;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_models_AppResult (*getCurrentUser)(libshared_kref_com_aibaby_repositories_UserRepository thiz);
              libshared_kref_com_aibaby_models_AppResult (*getFamily)(libshared_kref_com_aibaby_repositories_UserRepository thiz, const char* familyId);
              libshared_kref_com_aibaby_models_AppResult (*login)(libshared_kref_com_aibaby_repositories_UserRepository thiz, const char* phone, const char* code);
              libshared_kref_com_aibaby_models_AppResult (*logout)(libshared_kref_com_aibaby_repositories_UserRepository thiz);
              libshared_kref_com_aibaby_models_AppResult (*register_)(libshared_kref_com_aibaby_repositories_UserRepository thiz, const char* phone, const char* code);
              libshared_kref_com_aibaby_models_AppResult (*sendVerificationCode)(libshared_kref_com_aibaby_repositories_UserRepository thiz, const char* phone);
              libshared_kref_com_aibaby_models_AppResult (*updateProfile)(libshared_kref_com_aibaby_repositories_UserRepository thiz, libshared_kref_com_aibaby_models_User user);
            } UserRepository;
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter)();
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter_)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter_)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter_)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter_)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter_)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter_)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter_)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter_)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter_)();
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter__)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter__)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter__)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter__)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter__)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter__)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter__)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter__)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter__)();
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter___)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter___)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter___)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter___)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter___)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter___)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter___)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter___)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter___)();
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter____)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter____)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter____)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter____)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter____)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter____)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter____)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter____)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter____)();
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter______)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter______)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter______)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter______)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter______)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter______)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter______)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter______)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter______)();
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter_______)();
            libshared_kref_com_aibaby_repositories_ArticleRepository (*ArticleRepository_)();
            libshared_kref_com_aibaby_repositories_BabyRepository (*BabyRepository_)();
            libshared_kref_com_aibaby_repositories_ForumRepository (*ForumRepository_)();
            libshared_kref_com_aibaby_repositories_KickRepository (*KickRepository_)();
            libshared_kref_com_aibaby_repositories_PhotoRepository (*PhotoRepository_)();
            libshared_kref_com_aibaby_repositories_PreconceptionRepository (*PreconceptionRepository_)();
            libshared_kref_com_aibaby_repositories_PregnancyRepository (*PregnancyRepository_)();
            libshared_kref_com_aibaby_repositories_ReminderRepository (*ReminderRepository_)();
            libshared_kref_com_aibaby_repositories_UserRepository (*UserRepository_)();
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter________)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter________)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter________)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter________)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter________)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter________)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter________)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter________)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter________)();
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter__________)();
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter___________)();
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter____________)();
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter_____________)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter_____________)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter_____________)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter_____________)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter_____________)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter_____________)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter_____________)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter_____________)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter_____________)();
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter______________)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter______________)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter______________)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter______________)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter______________)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter______________)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter______________)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter______________)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter______________)();
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter_______________)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter_______________)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter_______________)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter_______________)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter_______________)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter_______________)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter_______________)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter_______________)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter_______________)();
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter________________)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter________________)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter________________)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter________________)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter________________)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter________________)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter________________)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter________________)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter________________)();
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter_________________)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter_________________)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter_________________)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter_________________)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter_________________)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter_________________)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter_________________)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter_________________)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter_________________)();
            libshared_KInt (*com_aibaby_repositories_ArticleRepositoryImpl$stableprop_getter__________________)();
            libshared_KInt (*com_aibaby_repositories_BabyRepositoryImpl$stableprop_getter__________________)();
            libshared_KInt (*com_aibaby_repositories_PregnancyRepositoryImpl$stableprop_getter__________________)();
            libshared_KInt (*com_aibaby_repositories_ReminderRepositoryImpl$stableprop_getter__________________)();
            libshared_KInt (*com_aibaby_repositories_StubForumRepository$stableprop_getter__________________)();
            libshared_KInt (*com_aibaby_repositories_StubKickRepository$stableprop_getter__________________)();
            libshared_KInt (*com_aibaby_repositories_StubPhotoRepository$stableprop_getter__________________)();
            libshared_KInt (*com_aibaby_repositories_StubPreconceptionRepository$stableprop_getter__________________)();
            libshared_KInt (*com_aibaby_repositories_UserRepositoryImpl$stableprop_getter__________________)();
          } repositories;
          struct {
            struct {
              struct {
                libshared_KType* (*_type)(void);
                libshared_kref_com_aibaby_screens_home_HomeNavigation (*HomeNavigation)(libshared_kref_kotlin_Function0 onPregnancy, libshared_kref_kotlin_Function0 onBaby, libshared_kref_kotlin_Function0 onCheckups, libshared_kref_kotlin_Function0 onVaccines, libshared_kref_kotlin_Function0 onInfoFeed, libshared_kref_kotlin_Function0 onReminders, libshared_kref_kotlin_Function1 onBabyDetail, libshared_kref_kotlin_Function0 onNotifications, libshared_kref_kotlin_Function0 onSettings, libshared_kref_kotlin_Function0 onForum, libshared_kref_kotlin_Function0 onForumDetail, libshared_kref_kotlin_Function0 onKick, libshared_kref_kotlin_Function0 onPhotos, libshared_kref_kotlin_Function0 onArticleDetail);
                libshared_kref_kotlin_Function0 (*get_onArticleDetail)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*get_onBaby)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function1 (*get_onBabyDetail)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*get_onCheckups)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*get_onForum)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*get_onForumDetail)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*get_onInfoFeed)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*get_onKick)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*get_onNotifications)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*get_onPhotos)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*get_onPregnancy)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*get_onReminders)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*get_onSettings)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*get_onVaccines)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*component1)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*component10)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*component11)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*component12)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*component13)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*component14)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*component2)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*component3)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*component4)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*component5)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*component6)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function1 (*component7)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*component8)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_kotlin_Function0 (*component9)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                libshared_kref_com_aibaby_screens_home_HomeNavigation (*copy)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz, libshared_kref_kotlin_Function0 onPregnancy, libshared_kref_kotlin_Function0 onBaby, libshared_kref_kotlin_Function0 onCheckups, libshared_kref_kotlin_Function0 onVaccines, libshared_kref_kotlin_Function0 onInfoFeed, libshared_kref_kotlin_Function0 onReminders, libshared_kref_kotlin_Function1 onBabyDetail, libshared_kref_kotlin_Function0 onNotifications, libshared_kref_kotlin_Function0 onSettings, libshared_kref_kotlin_Function0 onForum, libshared_kref_kotlin_Function0 onForumDetail, libshared_kref_kotlin_Function0 onKick, libshared_kref_kotlin_Function0 onPhotos, libshared_kref_kotlin_Function0 onArticleDetail);
                libshared_KBoolean (*equals)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz, libshared_kref_kotlin_Any other);
                libshared_KInt (*hashCode)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
                const char* (*toString)(libshared_kref_com_aibaby_screens_home_HomeNavigation thiz);
              } HomeNavigation;
              libshared_KInt (*com_aibaby_screens_home_HomeNavigation$stableprop_getter)();
            } home;
          } screens;
          struct {
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_theme_AIBabyColors (*_instance)();
              libshared_KULong (*get_AccentSoft)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_Background)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_Blue)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_BlueSoft)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_BlueText)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_Border)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_Error)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_FgSoft)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_Gold)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_GoldSoft)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_Info)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_OnBackground)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_OnPrimary)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_OnSurface)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_Pink)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_PinkSoft)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_Primary)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_Purple)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_PurpleSoft)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_SageLight)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_SageSolid)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_Success)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_Surface)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_TextPrimary)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_TextSecondary)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_Warning)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
              libshared_KULong (*get_WechatGreen)(libshared_kref_com_aibaby_theme_AIBabyColors thiz);
            } AIBabyColors;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_theme_AIBabyShape (*_instance)();
              libshared_kref_com_tencent_kuikly_compose_foundation_shape_RoundedCornerShape (*get_Button)(libshared_kref_com_aibaby_theme_AIBabyShape thiz);
              libshared_kref_com_tencent_kuikly_compose_foundation_shape_RoundedCornerShape (*get_Card)(libshared_kref_com_aibaby_theme_AIBabyShape thiz);
              libshared_kref_com_tencent_kuikly_compose_foundation_shape_RoundedCornerShape (*get_CardLg)(libshared_kref_com_aibaby_theme_AIBabyShape thiz);
              libshared_kref_com_tencent_kuikly_compose_foundation_shape_RoundedCornerShape (*get_CardSm)(libshared_kref_com_aibaby_theme_AIBabyShape thiz);
              libshared_kref_com_tencent_kuikly_compose_foundation_shape_RoundedCornerShape (*get_Circle)(libshared_kref_com_aibaby_theme_AIBabyShape thiz);
              libshared_kref_com_tencent_kuikly_compose_foundation_shape_RoundedCornerShape (*get_Pill)(libshared_kref_com_aibaby_theme_AIBabyShape thiz);
              libshared_kref_com_tencent_kuikly_compose_foundation_shape_RoundedCornerShape (*get_Small)(libshared_kref_com_aibaby_theme_AIBabyShape thiz);
            } AIBabyShape;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_theme_AIBabyType (*_instance)();
              libshared_kref_com_tencent_kuikly_compose_ui_text_TextStyle (*get_Body)(libshared_kref_com_aibaby_theme_AIBabyType thiz);
              libshared_kref_com_tencent_kuikly_compose_ui_text_TextStyle (*get_BodyStrong)(libshared_kref_com_aibaby_theme_AIBabyType thiz);
              libshared_kref_com_tencent_kuikly_compose_ui_text_TextStyle (*get_Display)(libshared_kref_com_aibaby_theme_AIBabyType thiz);
              libshared_kref_com_tencent_kuikly_compose_ui_text_TextStyle (*get_Meta)(libshared_kref_com_aibaby_theme_AIBabyType thiz);
              libshared_kref_com_tencent_kuikly_compose_ui_text_TextStyle (*get_MetaStrong)(libshared_kref_com_aibaby_theme_AIBabyType thiz);
              libshared_kref_com_tencent_kuikly_compose_ui_text_TextStyle (*get_Mono)(libshared_kref_com_aibaby_theme_AIBabyType thiz);
              libshared_kref_com_tencent_kuikly_compose_ui_text_TextStyle (*get_MonoSmall)(libshared_kref_com_aibaby_theme_AIBabyType thiz);
              libshared_kref_com_tencent_kuikly_compose_ui_text_TextStyle (*get_MonoTiny)(libshared_kref_com_aibaby_theme_AIBabyType thiz);
              libshared_kref_com_tencent_kuikly_compose_ui_text_TextStyle (*get_Subtitle)(libshared_kref_com_aibaby_theme_AIBabyType thiz);
              libshared_kref_com_tencent_kuikly_compose_ui_text_TextStyle (*get_Title)(libshared_kref_com_aibaby_theme_AIBabyType thiz);
            } AIBabyType;
            libshared_KInt (*com_aibaby_theme_AIBabyColors$stableprop_getter)();
            libshared_KInt (*com_aibaby_theme_AIBabyShape$stableprop_getter)();
            libshared_KInt (*com_aibaby_theme_AIBabyType$stableprop_getter)();
            libshared_KInt (*com_aibaby_theme_AIBabyColors$stableprop_getter_)();
            libshared_KInt (*com_aibaby_theme_AIBabyShape$stableprop_getter_)();
            libshared_KInt (*com_aibaby_theme_AIBabyType$stableprop_getter_)();
            libshared_KInt (*com_aibaby_theme_AIBabyColors$stableprop_getter__)();
            libshared_KInt (*com_aibaby_theme_AIBabyShape$stableprop_getter__)();
            libshared_KInt (*com_aibaby_theme_AIBabyType$stableprop_getter__)();
          } theme;
          struct {
            struct {
              struct {
                struct {
                  libshared_kref_com_aibaby_utils_PlatformUtils_Platform (*get)(); /* enum entry for APP. */
                } APP;
                struct {
                  libshared_kref_com_aibaby_utils_PlatformUtils_Platform (*get)(); /* enum entry for MINI_APP. */
                } MINI_APP;
                struct {
                  libshared_kref_com_aibaby_utils_PlatformUtils_Platform (*get)(); /* enum entry for WEB. */
                } WEB;
                struct {
                  libshared_kref_com_aibaby_utils_PlatformUtils_Platform (*get)(); /* enum entry for UNKNOWN. */
                } UNKNOWN;
                libshared_KType* (*_type)(void);
              } Platform;
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_utils_PlatformUtils (*_instance)();
              libshared_KFloat (*capsuleEndPadding)(libshared_kref_com_aibaby_utils_PlatformUtils thiz);
              libshared_KFloat (*endPadding)(libshared_kref_com_aibaby_utils_PlatformUtils thiz);
              libshared_kref_com_aibaby_utils_PlatformUtils_Platform (*getPlatform)(libshared_kref_com_aibaby_utils_PlatformUtils thiz);
              libshared_KFloat (*headerEndPadding)(libshared_kref_com_aibaby_utils_PlatformUtils thiz);
              libshared_KFloat (*horizontalPadding)(libshared_kref_com_aibaby_utils_PlatformUtils thiz);
              libshared_KBoolean (*isApp)(libshared_kref_com_aibaby_utils_PlatformUtils thiz);
              libshared_KBoolean (*isMiniApp)(libshared_kref_com_aibaby_utils_PlatformUtils thiz);
              libshared_KBoolean (*isWeb)(libshared_kref_com_aibaby_utils_PlatformUtils thiz);
              void (*setPlatform)(libshared_kref_com_aibaby_utils_PlatformUtils thiz, libshared_kref_com_aibaby_utils_PlatformUtils_Platform platform);
              libshared_KFloat (*statusBarPadding)(libshared_kref_com_aibaby_utils_PlatformUtils thiz);
            } PlatformUtils;
            libshared_KInt (*com_aibaby_utils_PlatformUtils$stableprop_getter)();
            libshared_KInt (*com_aibaby_utils_PlatformUtils$stableprop_getter_)();
            libshared_KInt (*com_aibaby_utils_PlatformUtils$stableprop_getter__)();
            libshared_KLong (*currentTimeMillis)();
          } utils;
          struct {
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_viewmodels_AuthViewModel (*AuthViewModel)(libshared_kref_com_aibaby_repositories_UserRepository userRepo, libshared_kref_kotlinx_coroutines_CoroutineScope scope);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_codeSent)(libshared_kref_com_aibaby_viewmodels_AuthViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_error)(libshared_kref_com_aibaby_viewmodels_AuthViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_isLoading)(libshared_kref_com_aibaby_viewmodels_AuthViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_user)(libshared_kref_com_aibaby_viewmodels_AuthViewModel thiz);
              void (*clearError)(libshared_kref_com_aibaby_viewmodels_AuthViewModel thiz);
              void (*login)(libshared_kref_com_aibaby_viewmodels_AuthViewModel thiz, const char* phone, const char* code);
              void (*logout)(libshared_kref_com_aibaby_viewmodels_AuthViewModel thiz);
              void (*register_)(libshared_kref_com_aibaby_viewmodels_AuthViewModel thiz, const char* phone, const char* code);
              void (*sendCode)(libshared_kref_com_aibaby_viewmodels_AuthViewModel thiz, const char* phone);
            } AuthViewModel;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_viewmodels_BabyViewModel (*BabyViewModel)(libshared_kref_com_aibaby_repositories_BabyRepository babyRepo, libshared_kref_kotlinx_coroutines_CoroutineScope scope);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_babies)(libshared_kref_com_aibaby_viewmodels_BabyViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_checkups)(libshared_kref_com_aibaby_viewmodels_BabyViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_error)(libshared_kref_com_aibaby_viewmodels_BabyViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_growthRecords)(libshared_kref_com_aibaby_viewmodels_BabyViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_isLoading)(libshared_kref_com_aibaby_viewmodels_BabyViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_selectedBaby)(libshared_kref_com_aibaby_viewmodels_BabyViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_vaccines)(libshared_kref_com_aibaby_viewmodels_BabyViewModel thiz);
              void (*addCheckup)(libshared_kref_com_aibaby_viewmodels_BabyViewModel thiz, libshared_kref_com_aibaby_models_Checkup checkup);
              void (*addGrowthRecord)(libshared_kref_com_aibaby_viewmodels_BabyViewModel thiz, libshared_kref_com_aibaby_models_GrowthRecord record);
              void (*addVaccine)(libshared_kref_com_aibaby_viewmodels_BabyViewModel thiz, libshared_kref_com_aibaby_models_Vaccine vaccine);
              void (*loadBabies)(libshared_kref_com_aibaby_viewmodels_BabyViewModel thiz, const char* familyId);
              void (*selectBaby)(libshared_kref_com_aibaby_viewmodels_BabyViewModel thiz, libshared_kref_com_aibaby_models_Baby baby);
            } BabyViewModel;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_viewmodels_ForumViewModel (*ForumViewModel)(libshared_kref_com_aibaby_repositories_ForumRepository repo, libshared_kref_kotlinx_coroutines_CoroutineScope scope);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_currentPost)(libshared_kref_com_aibaby_viewmodels_ForumViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_error)(libshared_kref_com_aibaby_viewmodels_ForumViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_isLoading)(libshared_kref_com_aibaby_viewmodels_ForumViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_posts)(libshared_kref_com_aibaby_viewmodels_ForumViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_replies)(libshared_kref_com_aibaby_viewmodels_ForumViewModel thiz);
              void (*createPost)(libshared_kref_com_aibaby_viewmodels_ForumViewModel thiz, libshared_kref_com_aibaby_models_ForumPost post);
              void (*createReply)(libshared_kref_com_aibaby_viewmodels_ForumViewModel thiz, libshared_kref_com_aibaby_models_ForumReply reply);
              void (*load)(libshared_kref_com_aibaby_viewmodels_ForumViewModel thiz);
              void (*loadPost)(libshared_kref_com_aibaby_viewmodels_ForumViewModel thiz, const char* id);
            } ForumViewModel;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_viewmodels_HomeViewModel (*HomeViewModel)(libshared_kref_com_aibaby_repositories_BabyRepository babyRepo, libshared_kref_com_aibaby_repositories_ArticleRepository articleRepo, libshared_kref_kotlinx_coroutines_CoroutineScope scope);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_articles)(libshared_kref_com_aibaby_viewmodels_HomeViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_babies)(libshared_kref_com_aibaby_viewmodels_HomeViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_error)(libshared_kref_com_aibaby_viewmodels_HomeViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_isLoading)(libshared_kref_com_aibaby_viewmodels_HomeViewModel thiz);
              void (*load)(libshared_kref_com_aibaby_viewmodels_HomeViewModel thiz, const char* familyId);
            } HomeViewModel;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_viewmodels_KickViewModel (*KickViewModel)(libshared_kref_com_aibaby_repositories_KickRepository repo, libshared_kref_kotlinx_coroutines_CoroutineScope scope);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_error)(libshared_kref_com_aibaby_viewmodels_KickViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_isLoading)(libshared_kref_com_aibaby_viewmodels_KickViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_records)(libshared_kref_com_aibaby_viewmodels_KickViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_todayKicks)(libshared_kref_com_aibaby_viewmodels_KickViewModel thiz);
              void (*load)(libshared_kref_com_aibaby_viewmodels_KickViewModel thiz, const char* pregnancyId);
              void (*recordKick)(libshared_kref_com_aibaby_viewmodels_KickViewModel thiz, libshared_kref_com_aibaby_models_KickRecord record);
            } KickViewModel;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_viewmodels_PhotoViewModel (*PhotoViewModel)(libshared_kref_com_aibaby_repositories_PhotoRepository repo, libshared_kref_kotlinx_coroutines_CoroutineScope scope);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_error)(libshared_kref_com_aibaby_viewmodels_PhotoViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_isLoading)(libshared_kref_com_aibaby_viewmodels_PhotoViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_photos)(libshared_kref_com_aibaby_viewmodels_PhotoViewModel thiz);
              void (*addPhoto)(libshared_kref_com_aibaby_viewmodels_PhotoViewModel thiz, libshared_kref_com_aibaby_models_PregnancyPhoto photo);
              void (*load)(libshared_kref_com_aibaby_viewmodels_PhotoViewModel thiz, const char* pregnancyId);
            } PhotoViewModel;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_viewmodels_PreconceptionViewModel (*PreconceptionViewModel)(libshared_kref_com_aibaby_repositories_PreconceptionRepository repo, libshared_kref_kotlinx_coroutines_CoroutineScope scope);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_bbtRecords)(libshared_kref_com_aibaby_viewmodels_PreconceptionViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_checkupRecords)(libshared_kref_com_aibaby_viewmodels_PreconceptionViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_error)(libshared_kref_com_aibaby_viewmodels_PreconceptionViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_intimacyRecords)(libshared_kref_com_aibaby_viewmodels_PreconceptionViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_isLoading)(libshared_kref_com_aibaby_viewmodels_PreconceptionViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_ovulationRecords)(libshared_kref_com_aibaby_viewmodels_PreconceptionViewModel thiz);
              void (*addBBT)(libshared_kref_com_aibaby_viewmodels_PreconceptionViewModel thiz, libshared_kref_com_aibaby_models_BBTRecord record);
              void (*addCheckup)(libshared_kref_com_aibaby_viewmodels_PreconceptionViewModel thiz, libshared_kref_com_aibaby_models_CheckupPre record);
              void (*addIntimacy)(libshared_kref_com_aibaby_viewmodels_PreconceptionViewModel thiz, libshared_kref_com_aibaby_models_IntimacyRecord record);
              void (*addOvulation)(libshared_kref_com_aibaby_viewmodels_PreconceptionViewModel thiz, libshared_kref_com_aibaby_models_OvulationRecord record);
              void (*load)(libshared_kref_com_aibaby_viewmodels_PreconceptionViewModel thiz, const char* userId);
            } PreconceptionViewModel;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_viewmodels_PregnancyViewModel (*PregnancyViewModel)(libshared_kref_com_aibaby_repositories_PregnancyRepository pregnancyRepo, libshared_kref_kotlinx_coroutines_CoroutineScope scope);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_error)(libshared_kref_com_aibaby_viewmodels_PregnancyViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_isLoading)(libshared_kref_com_aibaby_viewmodels_PregnancyViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_pregnancy)(libshared_kref_com_aibaby_viewmodels_PregnancyViewModel thiz);
              void (*endPregnancy)(libshared_kref_com_aibaby_viewmodels_PregnancyViewModel thiz, const char* id);
              void (*load)(libshared_kref_com_aibaby_viewmodels_PregnancyViewModel thiz, const char* familyId);
            } PregnancyViewModel;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_viewmodels_ReminderViewModel (*ReminderViewModel)(libshared_kref_com_aibaby_repositories_ReminderRepository reminderRepo, libshared_kref_kotlinx_coroutines_CoroutineScope scope);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_error)(libshared_kref_com_aibaby_viewmodels_ReminderViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_isLoading)(libshared_kref_com_aibaby_viewmodels_ReminderViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_reminders)(libshared_kref_com_aibaby_viewmodels_ReminderViewModel thiz);
              void (*addReminder)(libshared_kref_com_aibaby_viewmodels_ReminderViewModel thiz, libshared_kref_com_aibaby_models_Reminder reminder);
              void (*deleteReminder)(libshared_kref_com_aibaby_viewmodels_ReminderViewModel thiz, const char* id);
              void (*load)(libshared_kref_com_aibaby_viewmodels_ReminderViewModel thiz, const char* familyId);
              void (*markComplete)(libshared_kref_com_aibaby_viewmodels_ReminderViewModel thiz, const char* id);
            } ReminderViewModel;
            struct {
              libshared_KType* (*_type)(void);
              libshared_kref_com_aibaby_viewmodels_SettingsViewModel (*SettingsViewModel)(libshared_kref_com_aibaby_repositories_UserRepository userRepo, libshared_kref_kotlinx_coroutines_CoroutineScope scope);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_isLoading)(libshared_kref_com_aibaby_viewmodels_SettingsViewModel thiz);
              libshared_kref_kotlinx_coroutines_flow_StateFlow (*get_user)(libshared_kref_com_aibaby_viewmodels_SettingsViewModel thiz);
              void (*loadUser)(libshared_kref_com_aibaby_viewmodels_SettingsViewModel thiz);
              void (*logout)(libshared_kref_com_aibaby_viewmodels_SettingsViewModel thiz);
            } SettingsViewModel;
            libshared_KInt (*com_aibaby_viewmodels_AuthViewModel$stableprop_getter)();
            libshared_KInt (*com_aibaby_viewmodels_BabyViewModel$stableprop_getter)();
            libshared_KInt (*com_aibaby_viewmodels_ForumViewModel$stableprop_getter)();
            libshared_KInt (*com_aibaby_viewmodels_HomeViewModel$stableprop_getter)();
            libshared_KInt (*com_aibaby_viewmodels_KickViewModel$stableprop_getter)();
            libshared_KInt (*com_aibaby_viewmodels_PhotoViewModel$stableprop_getter)();
            libshared_KInt (*com_aibaby_viewmodels_PreconceptionViewModel$stableprop_getter)();
            libshared_KInt (*com_aibaby_viewmodels_PregnancyViewModel$stableprop_getter)();
            libshared_KInt (*com_aibaby_viewmodels_ReminderViewModel$stableprop_getter)();
            libshared_KInt (*com_aibaby_viewmodels_SettingsViewModel$stableprop_getter)();
            libshared_KInt (*com_aibaby_viewmodels_AuthViewModel$stableprop_getter_)();
            libshared_KInt (*com_aibaby_viewmodels_BabyViewModel$stableprop_getter_)();
            libshared_KInt (*com_aibaby_viewmodels_ForumViewModel$stableprop_getter_)();
            libshared_KInt (*com_aibaby_viewmodels_HomeViewModel$stableprop_getter_)();
            libshared_KInt (*com_aibaby_viewmodels_KickViewModel$stableprop_getter_)();
            libshared_KInt (*com_aibaby_viewmodels_PhotoViewModel$stableprop_getter_)();
            libshared_KInt (*com_aibaby_viewmodels_PreconceptionViewModel$stableprop_getter_)();
            libshared_KInt (*com_aibaby_viewmodels_PregnancyViewModel$stableprop_getter_)();
            libshared_KInt (*com_aibaby_viewmodels_ReminderViewModel$stableprop_getter_)();
            libshared_KInt (*com_aibaby_viewmodels_SettingsViewModel$stableprop_getter_)();
            libshared_KInt (*com_aibaby_viewmodels_AuthViewModel$stableprop_getter__)();
            libshared_KInt (*com_aibaby_viewmodels_BabyViewModel$stableprop_getter__)();
            libshared_KInt (*com_aibaby_viewmodels_ForumViewModel$stableprop_getter__)();
            libshared_KInt (*com_aibaby_viewmodels_HomeViewModel$stableprop_getter__)();
            libshared_KInt (*com_aibaby_viewmodels_KickViewModel$stableprop_getter__)();
            libshared_KInt (*com_aibaby_viewmodels_PhotoViewModel$stableprop_getter__)();
            libshared_KInt (*com_aibaby_viewmodels_PreconceptionViewModel$stableprop_getter__)();
            libshared_KInt (*com_aibaby_viewmodels_PregnancyViewModel$stableprop_getter__)();
            libshared_KInt (*com_aibaby_viewmodels_ReminderViewModel$stableprop_getter__)();
            libshared_KInt (*com_aibaby_viewmodels_SettingsViewModel$stableprop_getter__)();
            libshared_KInt (*com_aibaby_viewmodels_AuthViewModel$stableprop_getter___)();
            libshared_KInt (*com_aibaby_viewmodels_BabyViewModel$stableprop_getter___)();
            libshared_KInt (*com_aibaby_viewmodels_ForumViewModel$stableprop_getter___)();
            libshared_KInt (*com_aibaby_viewmodels_HomeViewModel$stableprop_getter___)();
            libshared_KInt (*com_aibaby_viewmodels_KickViewModel$stableprop_getter___)();
            libshared_KInt (*com_aibaby_viewmodels_PhotoViewModel$stableprop_getter___)();
            libshared_KInt (*com_aibaby_viewmodels_PreconceptionViewModel$stableprop_getter___)();
            libshared_KInt (*com_aibaby_viewmodels_PregnancyViewModel$stableprop_getter___)();
            libshared_KInt (*com_aibaby_viewmodels_ReminderViewModel$stableprop_getter___)();
            libshared_KInt (*com_aibaby_viewmodels_SettingsViewModel$stableprop_getter___)();
            libshared_KInt (*com_aibaby_viewmodels_AuthViewModel$stableprop_getter____)();
            libshared_KInt (*com_aibaby_viewmodels_BabyViewModel$stableprop_getter____)();
            libshared_KInt (*com_aibaby_viewmodels_ForumViewModel$stableprop_getter____)();
            libshared_KInt (*com_aibaby_viewmodels_HomeViewModel$stableprop_getter____)();
            libshared_KInt (*com_aibaby_viewmodels_KickViewModel$stableprop_getter____)();
            libshared_KInt (*com_aibaby_viewmodels_PhotoViewModel$stableprop_getter____)();
            libshared_KInt (*com_aibaby_viewmodels_PreconceptionViewModel$stableprop_getter____)();
            libshared_KInt (*com_aibaby_viewmodels_PregnancyViewModel$stableprop_getter____)();
            libshared_KInt (*com_aibaby_viewmodels_ReminderViewModel$stableprop_getter____)();
            libshared_KInt (*com_aibaby_viewmodels_SettingsViewModel$stableprop_getter____)();
            libshared_KInt (*com_aibaby_viewmodels_AuthViewModel$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_viewmodels_BabyViewModel$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_viewmodels_ForumViewModel$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_viewmodels_HomeViewModel$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_viewmodels_KickViewModel$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_viewmodels_PhotoViewModel$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_viewmodels_PreconceptionViewModel$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_viewmodels_PregnancyViewModel$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_viewmodels_ReminderViewModel$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_viewmodels_SettingsViewModel$stableprop_getter_____)();
            libshared_KInt (*com_aibaby_viewmodels_AuthViewModel$stableprop_getter______)();
            libshared_KInt (*com_aibaby_viewmodels_BabyViewModel$stableprop_getter______)();
            libshared_KInt (*com_aibaby_viewmodels_ForumViewModel$stableprop_getter______)();
            libshared_KInt (*com_aibaby_viewmodels_HomeViewModel$stableprop_getter______)();
            libshared_KInt (*com_aibaby_viewmodels_KickViewModel$stableprop_getter______)();
            libshared_KInt (*com_aibaby_viewmodels_PhotoViewModel$stableprop_getter______)();
            libshared_KInt (*com_aibaby_viewmodels_PreconceptionViewModel$stableprop_getter______)();
            libshared_KInt (*com_aibaby_viewmodels_PregnancyViewModel$stableprop_getter______)();
            libshared_KInt (*com_aibaby_viewmodels_ReminderViewModel$stableprop_getter______)();
            libshared_KInt (*com_aibaby_viewmodels_SettingsViewModel$stableprop_getter______)();
            libshared_KInt (*com_aibaby_viewmodels_AuthViewModel$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_viewmodels_BabyViewModel$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_viewmodels_ForumViewModel$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_viewmodels_HomeViewModel$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_viewmodels_KickViewModel$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_viewmodels_PhotoViewModel$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_viewmodels_PreconceptionViewModel$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_viewmodels_PregnancyViewModel$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_viewmodels_ReminderViewModel$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_viewmodels_SettingsViewModel$stableprop_getter_______)();
            libshared_KInt (*com_aibaby_viewmodels_AuthViewModel$stableprop_getter________)();
            libshared_KInt (*com_aibaby_viewmodels_BabyViewModel$stableprop_getter________)();
            libshared_KInt (*com_aibaby_viewmodels_ForumViewModel$stableprop_getter________)();
            libshared_KInt (*com_aibaby_viewmodels_HomeViewModel$stableprop_getter________)();
            libshared_KInt (*com_aibaby_viewmodels_KickViewModel$stableprop_getter________)();
            libshared_KInt (*com_aibaby_viewmodels_PhotoViewModel$stableprop_getter________)();
            libshared_KInt (*com_aibaby_viewmodels_PreconceptionViewModel$stableprop_getter________)();
            libshared_KInt (*com_aibaby_viewmodels_PregnancyViewModel$stableprop_getter________)();
            libshared_KInt (*com_aibaby_viewmodels_ReminderViewModel$stableprop_getter________)();
            libshared_KInt (*com_aibaby_viewmodels_SettingsViewModel$stableprop_getter________)();
            libshared_KInt (*com_aibaby_viewmodels_AuthViewModel$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_viewmodels_BabyViewModel$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_viewmodels_ForumViewModel$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_viewmodels_HomeViewModel$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_viewmodels_KickViewModel$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_viewmodels_PhotoViewModel$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_viewmodels_PreconceptionViewModel$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_viewmodels_PregnancyViewModel$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_viewmodels_ReminderViewModel$stableprop_getter_________)();
            libshared_KInt (*com_aibaby_viewmodels_SettingsViewModel$stableprop_getter_________)();
          } viewmodels;
          libshared_KInt (*com_aibaby_App$stableprop_getter)();
        } aibaby;
      } com;
      libshared_KInt (*initKuikly)();
    } root;
  } kotlin;
} libshared_ExportedSymbols;
extern libshared_ExportedSymbols* libshared_symbols(void);
#ifdef __cplusplus
}  /* extern "C" */
#endif
#endif  /* KONAN_LIBSHARED_H */
