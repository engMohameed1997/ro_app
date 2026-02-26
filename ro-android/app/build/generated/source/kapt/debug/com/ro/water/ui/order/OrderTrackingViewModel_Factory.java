package com.ro.water.ui.order;

import androidx.lifecycle.SavedStateHandle;
import com.ro.water.data.firebase.FirebaseLocationHelper;
import com.ro.water.data.firebase.FirebaseOrderHelper;
import com.ro.water.data.repository.OrderRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class OrderTrackingViewModel_Factory implements Factory<OrderTrackingViewModel> {
  private final Provider<OrderRepository> orderRepositoryProvider;

  private final Provider<FirebaseOrderHelper> firebaseOrderHelperProvider;

  private final Provider<FirebaseLocationHelper> firebaseLocationHelperProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public OrderTrackingViewModel_Factory(Provider<OrderRepository> orderRepositoryProvider,
      Provider<FirebaseOrderHelper> firebaseOrderHelperProvider,
      Provider<FirebaseLocationHelper> firebaseLocationHelperProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.orderRepositoryProvider = orderRepositoryProvider;
    this.firebaseOrderHelperProvider = firebaseOrderHelperProvider;
    this.firebaseLocationHelperProvider = firebaseLocationHelperProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public OrderTrackingViewModel get() {
    return newInstance(orderRepositoryProvider.get(), firebaseOrderHelperProvider.get(), firebaseLocationHelperProvider.get(), savedStateHandleProvider.get());
  }

  public static OrderTrackingViewModel_Factory create(
      Provider<OrderRepository> orderRepositoryProvider,
      Provider<FirebaseOrderHelper> firebaseOrderHelperProvider,
      Provider<FirebaseLocationHelper> firebaseLocationHelperProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new OrderTrackingViewModel_Factory(orderRepositoryProvider, firebaseOrderHelperProvider, firebaseLocationHelperProvider, savedStateHandleProvider);
  }

  public static OrderTrackingViewModel newInstance(OrderRepository orderRepository,
      FirebaseOrderHelper firebaseOrderHelper, FirebaseLocationHelper firebaseLocationHelper,
      SavedStateHandle savedStateHandle) {
    return new OrderTrackingViewModel(orderRepository, firebaseOrderHelper, firebaseLocationHelper, savedStateHandle);
  }
}
