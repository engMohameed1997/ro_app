package com.ro.water.ui.map;

import com.ro.water.data.repository.OrderRepository;
import com.ro.water.data.repository.VendorRepository;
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
public final class MapViewModel_Factory implements Factory<MapViewModel> {
  private final Provider<VendorRepository> vendorRepositoryProvider;

  private final Provider<OrderRepository> orderRepositoryProvider;

  public MapViewModel_Factory(Provider<VendorRepository> vendorRepositoryProvider,
      Provider<OrderRepository> orderRepositoryProvider) {
    this.vendorRepositoryProvider = vendorRepositoryProvider;
    this.orderRepositoryProvider = orderRepositoryProvider;
  }

  @Override
  public MapViewModel get() {
    return newInstance(vendorRepositoryProvider.get(), orderRepositoryProvider.get());
  }

  public static MapViewModel_Factory create(Provider<VendorRepository> vendorRepositoryProvider,
      Provider<OrderRepository> orderRepositoryProvider) {
    return new MapViewModel_Factory(vendorRepositoryProvider, orderRepositoryProvider);
  }

  public static MapViewModel newInstance(VendorRepository vendorRepository,
      OrderRepository orderRepository) {
    return new MapViewModel(vendorRepository, orderRepository);
  }
}
