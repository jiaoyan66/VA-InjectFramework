/*
 * This file is auto-generated.  DO NOT MODIFY.
 */
package com.lody.virtual.server;
public interface IPackageInstaller extends android.os.IInterface
{
  /** Default implementation for IPackageInstaller. */
  public static class Default implements com.lody.virtual.server.IPackageInstaller
  {
    @Override public int createSession(com.lody.virtual.server.pm.installer.SessionParams params, java.lang.String installerPackageName, int userId) throws android.os.RemoteException
    {
      return 0;
    }
    @Override public void updateSessionAppIcon(int sessionId, android.graphics.Bitmap appIcon) throws android.os.RemoteException
    {
    }
    @Override public void updateSessionAppLabel(int sessionId, java.lang.String appLabel) throws android.os.RemoteException
    {
    }
    @Override public void abandonSession(int sessionId) throws android.os.RemoteException
    {
    }
    @Override public android.content.pm.IPackageInstallerSession openSession(int sessionId) throws android.os.RemoteException
    {
      return null;
    }
    @Override public com.lody.virtual.server.pm.installer.SessionInfo getSessionInfo(int sessionId) throws android.os.RemoteException
    {
      return null;
    }
    @Override public com.lody.virtual.remote.VParceledListSlice getAllSessions(int userId) throws android.os.RemoteException
    {
      return null;
    }
    @Override public com.lody.virtual.remote.VParceledListSlice getMySessions(java.lang.String installerPackageName, int userId) throws android.os.RemoteException
    {
      return null;
    }
    @Override public void registerCallback(android.content.pm.IPackageInstallerCallback callback, int userId) throws android.os.RemoteException
    {
    }
    @Override public void unregisterCallback(android.content.pm.IPackageInstallerCallback callback) throws android.os.RemoteException
    {
    }
    @Override public void uninstall(java.lang.String packageName, java.lang.String callerPackageName, int flags, android.content.IntentSender statusReceiver, int userId) throws android.os.RemoteException
    {
    }
    @Override public void setPermissionsResult(int sessionId, boolean accepted) throws android.os.RemoteException
    {
    }
    @Override
    public android.os.IBinder asBinder() {
      return null;
    }
  }
  /** Local-side IPC implementation stub class. */
  public static abstract class Stub extends android.os.Binder implements com.lody.virtual.server.IPackageInstaller
  {
    /** Construct the stub at attach it to the interface. */
    public Stub()
    {
      this.attachInterface(this, DESCRIPTOR);
    }
    /**
     * Cast an IBinder object into an com.lody.virtual.server.IPackageInstaller interface,
     * generating a proxy if needed.
     */
    public static com.lody.virtual.server.IPackageInstaller asInterface(android.os.IBinder obj)
    {
      if ((obj==null)) {
        return null;
      }
      android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
      if (((iin!=null)&&(iin instanceof com.lody.virtual.server.IPackageInstaller))) {
        return ((com.lody.virtual.server.IPackageInstaller)iin);
      }
      return new com.lody.virtual.server.IPackageInstaller.Stub.Proxy(obj);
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
        case TRANSACTION_createSession:
        {
          com.lody.virtual.server.pm.installer.SessionParams _arg0;
          _arg0 = _Parcel.readTypedObject(data, com.lody.virtual.server.pm.installer.SessionParams.CREATOR);
          java.lang.String _arg1;
          _arg1 = data.readString();
          int _arg2;
          _arg2 = data.readInt();
          int _result = this.createSession(_arg0, _arg1, _arg2);
          reply.writeNoException();
          reply.writeInt(_result);
          break;
        }
        case TRANSACTION_updateSessionAppIcon:
        {
          int _arg0;
          _arg0 = data.readInt();
          android.graphics.Bitmap _arg1;
          _arg1 = _Parcel.readTypedObject(data, android.graphics.Bitmap.CREATOR);
          this.updateSessionAppIcon(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_updateSessionAppLabel:
        {
          int _arg0;
          _arg0 = data.readInt();
          java.lang.String _arg1;
          _arg1 = data.readString();
          this.updateSessionAppLabel(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_abandonSession:
        {
          int _arg0;
          _arg0 = data.readInt();
          this.abandonSession(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_openSession:
        {
          int _arg0;
          _arg0 = data.readInt();
          android.content.pm.IPackageInstallerSession _result = this.openSession(_arg0);
          reply.writeNoException();
          reply.writeStrongInterface(_result);
          break;
        }
        case TRANSACTION_getSessionInfo:
        {
          int _arg0;
          _arg0 = data.readInt();
          com.lody.virtual.server.pm.installer.SessionInfo _result = this.getSessionInfo(_arg0);
          reply.writeNoException();
          _Parcel.writeTypedObject(reply, _result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_getAllSessions:
        {
          int _arg0;
          _arg0 = data.readInt();
          com.lody.virtual.remote.VParceledListSlice _result = this.getAllSessions(_arg0);
          reply.writeNoException();
          _Parcel.writeTypedObject(reply, _result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_getMySessions:
        {
          java.lang.String _arg0;
          _arg0 = data.readString();
          int _arg1;
          _arg1 = data.readInt();
          com.lody.virtual.remote.VParceledListSlice _result = this.getMySessions(_arg0, _arg1);
          reply.writeNoException();
          _Parcel.writeTypedObject(reply, _result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
          break;
        }
        case TRANSACTION_registerCallback:
        {
          android.content.pm.IPackageInstallerCallback _arg0;
          _arg0 = android.content.pm.IPackageInstallerCallback.Stub.asInterface(data.readStrongBinder());
          int _arg1;
          _arg1 = data.readInt();
          this.registerCallback(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_unregisterCallback:
        {
          android.content.pm.IPackageInstallerCallback _arg0;
          _arg0 = android.content.pm.IPackageInstallerCallback.Stub.asInterface(data.readStrongBinder());
          this.unregisterCallback(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_uninstall:
        {
          java.lang.String _arg0;
          _arg0 = data.readString();
          java.lang.String _arg1;
          _arg1 = data.readString();
          int _arg2;
          _arg2 = data.readInt();
          android.content.IntentSender _arg3;
          _arg3 = _Parcel.readTypedObject(data, android.content.IntentSender.CREATOR);
          int _arg4;
          _arg4 = data.readInt();
          this.uninstall(_arg0, _arg1, _arg2, _arg3, _arg4);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_setPermissionsResult:
        {
          int _arg0;
          _arg0 = data.readInt();
          boolean _arg1;
          _arg1 = (0!=data.readInt());
          this.setPermissionsResult(_arg0, _arg1);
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
    private static class Proxy implements com.lody.virtual.server.IPackageInstaller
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
      @Override public int createSession(com.lody.virtual.server.pm.installer.SessionParams params, java.lang.String installerPackageName, int userId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        int _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _Parcel.writeTypedObject(_data, params, 0);
          _data.writeString(installerPackageName);
          _data.writeInt(userId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_createSession, _data, _reply, 0);
          _reply.readException();
          _result = _reply.readInt();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      @Override public void updateSessionAppIcon(int sessionId, android.graphics.Bitmap appIcon) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(sessionId);
          _Parcel.writeTypedObject(_data, appIcon, 0);
          boolean _status = mRemote.transact(Stub.TRANSACTION_updateSessionAppIcon, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void updateSessionAppLabel(int sessionId, java.lang.String appLabel) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(sessionId);
          _data.writeString(appLabel);
          boolean _status = mRemote.transact(Stub.TRANSACTION_updateSessionAppLabel, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void abandonSession(int sessionId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(sessionId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_abandonSession, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public android.content.pm.IPackageInstallerSession openSession(int sessionId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        android.content.pm.IPackageInstallerSession _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(sessionId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_openSession, _data, _reply, 0);
          _reply.readException();
          _result = android.content.pm.IPackageInstallerSession.Stub.asInterface(_reply.readStrongBinder());
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      @Override public com.lody.virtual.server.pm.installer.SessionInfo getSessionInfo(int sessionId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        com.lody.virtual.server.pm.installer.SessionInfo _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(sessionId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getSessionInfo, _data, _reply, 0);
          _reply.readException();
          _result = _Parcel.readTypedObject(_reply, com.lody.virtual.server.pm.installer.SessionInfo.CREATOR);
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      @Override public com.lody.virtual.remote.VParceledListSlice getAllSessions(int userId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        com.lody.virtual.remote.VParceledListSlice _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(userId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getAllSessions, _data, _reply, 0);
          _reply.readException();
          _result = _Parcel.readTypedObject(_reply, com.lody.virtual.remote.VParceledListSlice.CREATOR);
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      @Override public com.lody.virtual.remote.VParceledListSlice getMySessions(java.lang.String installerPackageName, int userId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        com.lody.virtual.remote.VParceledListSlice _result;
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeString(installerPackageName);
          _data.writeInt(userId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_getMySessions, _data, _reply, 0);
          _reply.readException();
          _result = _Parcel.readTypedObject(_reply, com.lody.virtual.remote.VParceledListSlice.CREATOR);
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
        return _result;
      }
      @Override public void registerCallback(android.content.pm.IPackageInstallerCallback callback, int userId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(callback);
          _data.writeInt(userId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_registerCallback, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void unregisterCallback(android.content.pm.IPackageInstallerCallback callback) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeStrongInterface(callback);
          boolean _status = mRemote.transact(Stub.TRANSACTION_unregisterCallback, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void uninstall(java.lang.String packageName, java.lang.String callerPackageName, int flags, android.content.IntentSender statusReceiver, int userId) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeString(packageName);
          _data.writeString(callerPackageName);
          _data.writeInt(flags);
          _Parcel.writeTypedObject(_data, statusReceiver, 0);
          _data.writeInt(userId);
          boolean _status = mRemote.transact(Stub.TRANSACTION_uninstall, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void setPermissionsResult(int sessionId, boolean accepted) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(sessionId);
          _data.writeInt(((accepted)?(1):(0)));
          boolean _status = mRemote.transact(Stub.TRANSACTION_setPermissionsResult, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
    }
    static final int TRANSACTION_createSession = (android.os.IBinder.FIRST_CALL_TRANSACTION + 0);
    static final int TRANSACTION_updateSessionAppIcon = (android.os.IBinder.FIRST_CALL_TRANSACTION + 1);
    static final int TRANSACTION_updateSessionAppLabel = (android.os.IBinder.FIRST_CALL_TRANSACTION + 2);
    static final int TRANSACTION_abandonSession = (android.os.IBinder.FIRST_CALL_TRANSACTION + 3);
    static final int TRANSACTION_openSession = (android.os.IBinder.FIRST_CALL_TRANSACTION + 4);
    static final int TRANSACTION_getSessionInfo = (android.os.IBinder.FIRST_CALL_TRANSACTION + 5);
    static final int TRANSACTION_getAllSessions = (android.os.IBinder.FIRST_CALL_TRANSACTION + 6);
    static final int TRANSACTION_getMySessions = (android.os.IBinder.FIRST_CALL_TRANSACTION + 7);
    static final int TRANSACTION_registerCallback = (android.os.IBinder.FIRST_CALL_TRANSACTION + 8);
    static final int TRANSACTION_unregisterCallback = (android.os.IBinder.FIRST_CALL_TRANSACTION + 9);
    static final int TRANSACTION_uninstall = (android.os.IBinder.FIRST_CALL_TRANSACTION + 10);
    static final int TRANSACTION_setPermissionsResult = (android.os.IBinder.FIRST_CALL_TRANSACTION + 11);
  }
  public static final java.lang.String DESCRIPTOR = "com.lody.virtual.server.IPackageInstaller";
  public int createSession(com.lody.virtual.server.pm.installer.SessionParams params, java.lang.String installerPackageName, int userId) throws android.os.RemoteException;
  public void updateSessionAppIcon(int sessionId, android.graphics.Bitmap appIcon) throws android.os.RemoteException;
  public void updateSessionAppLabel(int sessionId, java.lang.String appLabel) throws android.os.RemoteException;
  public void abandonSession(int sessionId) throws android.os.RemoteException;
  public android.content.pm.IPackageInstallerSession openSession(int sessionId) throws android.os.RemoteException;
  public com.lody.virtual.server.pm.installer.SessionInfo getSessionInfo(int sessionId) throws android.os.RemoteException;
  public com.lody.virtual.remote.VParceledListSlice getAllSessions(int userId) throws android.os.RemoteException;
  public com.lody.virtual.remote.VParceledListSlice getMySessions(java.lang.String installerPackageName, int userId) throws android.os.RemoteException;
  public void registerCallback(android.content.pm.IPackageInstallerCallback callback, int userId) throws android.os.RemoteException;
  public void unregisterCallback(android.content.pm.IPackageInstallerCallback callback) throws android.os.RemoteException;
  public void uninstall(java.lang.String packageName, java.lang.String callerPackageName, int flags, android.content.IntentSender statusReceiver, int userId) throws android.os.RemoteException;
  public void setPermissionsResult(int sessionId, boolean accepted) throws android.os.RemoteException;
  /** @hide */
  static class _Parcel {
    static private <T> T readTypedObject(
        android.os.Parcel parcel,
        android.os.Parcelable.Creator<T> c) {
      if (parcel.readInt() != 0) {
          return c.createFromParcel(parcel);
      } else {
          return null;
      }
    }
    static private <T extends android.os.Parcelable> void writeTypedObject(
        android.os.Parcel parcel, T value, int parcelableFlags) {
      if (value != null) {
        parcel.writeInt(1);
        value.writeToParcel(parcel, parcelableFlags);
      } else {
        parcel.writeInt(0);
      }
    }
  }
}
