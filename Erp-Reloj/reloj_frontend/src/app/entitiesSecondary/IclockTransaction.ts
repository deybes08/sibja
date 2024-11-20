export class IclockTransaction {

    id: number;
    empCode: string;
    punchTime: Date;
    punchState: string;
    verifyType: number;
    workCode: string;
    terminalSn: string;
    terminalAlias: string;
    areaAlias: string;
    longitude: number;
    latitude: number;
    gps_location: string;
    mobile: string;
    source: number;
    purpose: number;
    crc: string;
    isAttendance: number;
    reserved: string;
    uploadTime: Date;
    syncStatus: number;
    syncTime: Date;
    isMask: number;
    temperature: number;
    empId: number;
    terminalId: number;
    companyCode: string;
}