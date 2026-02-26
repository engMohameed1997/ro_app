package com.ro.water.ui.vendor;

import com.google.firebase.database.FirebaseDatabase;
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
public final class VendorDashboardViewModel_Factory implements Factory<VendorDashboardViewModel> {
  private final Provider<VendorRepository> vendorRepositoryProvider;

  private final Provider<OrderRepository> orderRepositoryProvider;

  private final Provider<FirebaseDatabase> firebaseDatabaseProvider;

  public VendorDashboardViewModel_Factory(Provider<VendorRepository> vendorRepositoryProvider,
      Provider<OrderRepository> orderRepositoryProvider,
      Provider<FirebaseDatabase> firebaseDatabaseProvider) {
    this.vendorRepositoryProvider = vendorRepositoryProvider;
    this.orderRepositoryProvider = orderRepositoryProvider;
    this.firebaseDatabaseProvider = firebaseDatabaseProvider;
  }

  @Override
  public VendorDashboardViewModel get() {
    return newInstance(vendorRepositoryProvider.get(), orderRepositoryProvider.get(), firebaseDatabaseProvider.get());
  }

  public static VendorDashboardViewModel_Factory create(
      Provider<VendorRepository> vendorRepositoryProvider,
      Provider<OrderRepository> orderRepositoryProvider,
      Provider<FirebaseDatabase> firebaseDatabaseProvider) {
    return new VendorDashboardViewModel_Factory(vendorRepositoryProvider, orderRepositoryProvider, firebaseDatabaseProvider);
  }

  public static VendorDashboardViewModel newInstance(VendorRepository vendorRepository,
      OrderRepository orderRepository, FirebaseDatabase firebaseDatabase) {
    return new VendorDashboardViewModel(vendorRepository, orderRepository, firebaseDatabase);
  }
}
