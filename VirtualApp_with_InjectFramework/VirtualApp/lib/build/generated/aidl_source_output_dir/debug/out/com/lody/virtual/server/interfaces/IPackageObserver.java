/*
 * This file is auto-generated.  DO NOT MODIFY.
 */
package com.lody.virtual.server.interfaces;
public interface IPackageObserver extends android.os.IInterface
{
  /** Default implementation for IPackageObserver. */
  public static class Default implements com.lody.virtual.server.interfaces.IPackageObserver
  {
    @Override public void onPackageInstalled(java.lang.String packageName) throws android.os.RemoteException
    {
    }
    @Override public void onPackageUninstalled(java.lang.String packageName) throws android.os.RemoteException
    {
    }
    @Override public void onPackageInstalledAsUser(int userId, java.lang.String packageName) throws android.os.RemoteException
    {
    }
    @Override public void onPackageUninstalledAsUser(int userId, java.lang.String packageName) throws android.os.RemoteException
    {
    }
    @Override
    public android.os.IBinder asBinder() {
      return null;
    }
  }
  /** Local-side IPC implementation stub class. */
  public static abstract class Stub extends android.os.Binder implements com.lody.virtual.server.interfaces.IPackageObserver
  {
    /** Construct the stub at attach it to the interface. */
    public Stub()
    {
      this.attachInterface(this, DESCRIPTOR);
    }
    /**
     * Cast an IBinder object into an com.lody.virtual.server.interfaces.IPackageObserver interface,
     * generating a proxy if needed.
     */
    public static com.lody.virtual.server.interfaces.IPackageObserver asInterface(android.os.IBinder obj)
    {
      if ((obj==null)) {
        return null;
      }
      android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
      if (((iin!=null)&&(iin instanceof com.lody.virtual.server.interfaces.IPackageObserver))) {
        return ((com.lody.virtual.server.interfaces.IPackageObserver)iin);
      }
      return new com.lody.virtual.server.interfaces.IPackageObserver.Stub.Proxy(obj);
    }
    @Override public android.os.IBinder asBinder()
    {
      return this;
    }
    @Override public boolean onTransact(int code, android.os.Parcel data, android.os.Parcel reply, int flags) throws android.os.RemoteException
    {
      java.lang.String descriptor = DESCRIPTOR;
      if (code >= android.os.IBinder.FIRST_CALL_TRANSACTION && code <= android.os.IBinder.LAST_CALL_TRANSACTION) {
        data.enforceInterface(descriptor);
      }
      switch (code)
      {
        case INTERFACE_TRANSACTION:
        {
          reply.writeString(descriptor);
          return true;
        }
      }
      switch (code)
      {
        case TRANSACTION_onPackageInstalled:
        {
          java.lang.String _arg0;
          _arg0 = data.readString();
          this.onPackageInstalled(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_onPackageUninstalled:
        {
          java.lang.String _arg0;
          _arg0 = data.readString();
          this.onPackageUninstalled(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_onPackageInstalledAsUser:
        {
          int _arg0;
          _arg0 = data.readInt();
          java.lang.String _arg1;
          _arg1 = data.readString();
          this.onPackageInstalledAsUser(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_onPackageUninstalledAsUser:
        {
          int _arg0;
          _arg0 = data.readInt();
          java.lang.String _arg1;
          _arg1 = data.readString();
          this.onPackageUninstalledAsUser(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        default:
        {
          return super.onTransact(code, data, reply, flags);
        }
      }
      return true;
    }
    private static class Proxy implements com.lody.virtual.server.interfaces.IPackageObserver
    {
      private android.os.IBinder mRemote;
      Proxy(android.os.IBinder remote)
      {
        mRemote = remote;
      }
      @Override public android.os.IBinder asBinder()
      {
        return mRemote;
      }
      public java.lang.String getInterfaceDescriptor()
      {
        return DESCRIPTOR;
      }
      @Override public void onPackageInstalled(java.lang.String packageName) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeString(packageName);
          boolean _status = mRemote.transact(Stub.TRANSACTION_onPackageInstalled, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void onPackageUninstalled(java.lang.String packageName) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeString(packageName);
          boolean _status = mRemote.transact(Stub.TRANSACTION_onPackageUninstalled, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void onPackageInstalledAsUser(int userId, java.lang.String packageName) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(userId);
          _data.writeString(packageName);
          boolean _status = mRemote.transact(Stub.TRANSACTION_onPackageInstalledAsUser, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void onPackageUninstalledAsUser(int userId, java.lang.String packageName) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(userId);
          _data.writeString(packageName);
          boolean _status = mRemote.transact(Stub.TRANSACTION_onPackageUninstalledAsUser, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
    }
    static final int TRANSACTION_onPackageInstalled = (android.os.IBinder.FIRST_CALL_TRANSACTION + 0);
    static final int TRANSACTION_onPackageUninstalled = (android.os.IBinder.FIRST_CALL_TRANSACTION + 1);
    static final int TRANSACTION_onPackageInstalledAsUser = (android.os.IBinder.FIRST_CALL_TRANSACTION + 2);
    static final int TRANSACTION_onPackageUninstalledAsUser = (android.os.IBinder.FIRST_CALL_TRANSACTION + 3);
  }
  public static final java.lang.String DESCRIPTOR = "com.lody.virtual.server.interfaces.IPackageObserver";
  public void onPackageInstalled(java.lang.String packageName) throws android.os.RemoteException;
  public void onPackageUninstalled(java.lang.String packageName) throws android.os.RemoteException;
  public void onPackageInstalledAsUser(int userId, java.lang.String packageName) throws android.os.RemoteException;
  public void onPackageUninstalledAsUser(int userId, java.lang.String packageName) throws android.os.RemoteException;
}
