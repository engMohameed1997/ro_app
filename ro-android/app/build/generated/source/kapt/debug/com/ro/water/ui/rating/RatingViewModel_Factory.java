package com.ro.water.ui.rating;

import androidx.lifecycle.SavedStateHandle;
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
public final class RatingViewModel_Factory implements Factory<RatingViewModel> {
  private final Provider<OrderRepository> orderRepositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public RatingViewModel_Factory(Provider<OrderRepository> orderRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.orderRepositoryProvider = orderRepositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public RatingViewModel get() {
    return newInstance(orderRepositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static RatingViewModel_Factory create(Provider<OrderRepository> orderRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new RatingViewModel_Factory(orderRepositoryProvider, savedStateHandleProvider);
  }

  public static RatingViewModel newInstance(OrderRepository orderRepository,
      SavedStateHandle savedStateHandle) {
    return new RatingViewModel(orderRepository, savedStateHandle);
  }
}
