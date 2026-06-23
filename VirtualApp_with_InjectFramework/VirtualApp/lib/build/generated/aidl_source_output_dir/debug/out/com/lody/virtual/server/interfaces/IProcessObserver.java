/*
 * This file is auto-generated.  DO NOT MODIFY.
 */
package com.lody.virtual.server.interfaces;
public interface IProcessObserver extends android.os.IInterface
{
  /** Default implementation for IProcessObserver. */
  public static class Default implements com.lody.virtual.server.interfaces.IProcessObserver
  {
    @Override public void onProcessCreated(java.lang.String pkg, java.lang.String processName) throws android.os.RemoteException
    {
    }
    @Override public void onProcessDied(java.lang.String pkg, java.lang.String processName) throws android.os.RemoteException
    {
    }
    @Override
    public android.os.IBinder asBinder() {
      return null;
    }
  }
  /** Local-side IPC implementation stub class. */
  public static abstract class Stub extends android.os.Binder implements com.lody.virtual.server.interfaces.IProcessObserver
  {
    /** Construct the stub at attach it to the interface. */
    public Stub()
    {
      this.attachInterface(this, DESCRIPTOR);
    }
    /**
     * Cast an IBinder object into an com.lody.virtual.server.interfaces.IProcessObserver interface,
     * generating a proxy if needed.
     */
    public static com.lody.virtual.server.interfaces.IProcessObserver asInterface(android.os.IBinder obj)
    {
      if ((obj==null)) {
        return null;
      }
      android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
      if (((iin!=null)&&(iin instanceof com.lody.virtual.server.interfaces.IProcessObserver))) {
        return ((com.lody.virtual.server.interfaces.IProcessObserver)iin);
      }
      return new com.lody.virtual.server.interfaces.IProcessObserver.Stub.Proxy(obj);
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
        case TRANSACTION_onProcessCreated:
        {
          java.lang.String _arg0;
          _arg0 = data.readString();
          java.lang.String _arg1;
          _arg1 = data.readString();
          this.onProcessCreated(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_onProcessDied:
        {
          java.lang.String _arg0;
          _arg0 = data.readString();
          java.lang.String _arg1;
          _arg1 = data.readString();
          this.onProcessDied(_arg0, _arg1);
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
    private static class Proxy implements com.lody.virtual.server.interfaces.IProcessObserver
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
      @Override public void onProcessCreated(java.lang.String pkg, java.lang.String processName) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeString(pkg);
          _data.writeString(processName);
          boolean _status = mRemote.transact(Stub.TRANSACTION_onProcessCreated, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void onProcessDied(java.lang.String pkg, java.lang.String processName) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeString(pkg);
          _data.writeString(processName);
          boolean _status = mRemote.transact(Stub.TRANSACTION_onProcessDied, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
    }
    static final int TRANSACTION_onProcessCreated = (android.os.IBinder.FIRST_CALL_TRANSACTION + 0);
    static final int TRANSACTION_onProcessDied = (android.os.IBinder.FIRST_CALL_TRANSACTION + 1);
  }
  public static final java.lang.String DESCRIPTOR = "com.lody.virtual.server.interfaces.IProcessObserver";
  public void onProcessCreated(java.lang.String pkg, java.lang.String processName) throws android.os.RemoteException;
  public void onProcessDied(java.lang.String pkg, java.lang.String processName) throws android.os.RemoteException;
}
