/*
 * This file is auto-generated.  DO NOT MODIFY.
 */
package com.lody.virtual.server.interfaces;
public interface IAppRequestListener extends android.os.IInterface
{
  /** Default implementation for IAppRequestListener. */
  public static class Default implements com.lody.virtual.server.interfaces.IAppRequestListener
  {
    @Override public void onRequestInstall(java.lang.String path) throws android.os.RemoteException
    {
    }
    @Override public void onRequestUninstall(java.lang.String pkg) throws android.os.RemoteException
    {
    }
    @Override
    public android.os.IBinder asBinder() {
      return null;
    }
  }
  /** Local-side IPC implementation stub class. */
  public static abstract class Stub extends android.os.Binder implements com.lody.virtual.server.interfaces.IAppRequestListener
  {
    /** Construct the stub at attach it to the interface. */
    public Stub()
    {
      this.attachInterface(this, DESCRIPTOR);
    }
    /**
     * Cast an IBinder object into an com.lody.virtual.server.interfaces.IAppRequestListener interface,
     * generating a proxy if needed.
     */
    public static com.lody.virtual.server.interfaces.IAppRequestListener asInterface(android.os.IBinder obj)
    {
      if ((obj==null)) {
        return null;
      }
      android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
      if (((iin!=null)&&(iin instanceof com.lody.virtual.server.interfaces.IAppRequestListener))) {
        return ((com.lody.virtual.server.interfaces.IAppRequestListener)iin);
      }
      return new com.lody.virtual.server.interfaces.IAppRequestListener.Stub.Proxy(obj);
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
        case TRANSACTION_onRequestInstall:
        {
          java.lang.String _arg0;
          _arg0 = data.readString();
          this.onRequestInstall(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_onRequestUninstall:
        {
          java.lang.String _arg0;
          _arg0 = data.readString();
          this.onRequestUninstall(_arg0);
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
    private static class Proxy implements com.lody.virtual.server.interfaces.IAppRequestListener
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
      @Override public void onRequestInstall(java.lang.String path) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeString(path);
          boolean _status = mRemote.transact(Stub.TRANSACTION_onRequestInstall, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void onRequestUninstall(java.lang.String pkg) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeString(pkg);
          boolean _status = mRemote.transact(Stub.TRANSACTION_onRequestUninstall, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
    }
    static final int TRANSACTION_onRequestInstall = (android.os.IBinder.FIRST_CALL_TRANSACTION + 0);
    static final int TRANSACTION_onRequestUninstall = (android.os.IBinder.FIRST_CALL_TRANSACTION + 1);
  }
  public static final java.lang.String DESCRIPTOR = "com.lody.virtual.server.interfaces.IAppRequestListener";
  public void onRequestInstall(java.lang.String path) throws android.os.RemoteException;
  public void onRequestUninstall(java.lang.String pkg) throws android.os.RemoteException;
}
