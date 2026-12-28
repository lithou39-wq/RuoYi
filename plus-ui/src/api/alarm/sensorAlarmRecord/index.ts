import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { SensorAlarmRecordVO, SensorAlarmRecordForm, SensorAlarmRecordQuery } from '@/api/alarm/sensorAlarmRecord/types';

/**
 * 查询传感器报警记录列表
 * @param query
 * @returns {*}
 */

export const listSensorAlarmRecord = (query?: SensorAlarmRecordQuery): AxiosPromise<SensorAlarmRecordVO[]> => {
  return request({
    url: '/alarm/sensorAlarmRecord/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询传感器报警记录详细
 * @param id
 */
export const getSensorAlarmRecord = (id: string | number): AxiosPromise<SensorAlarmRecordVO> => {
  return request({
    url: '/alarm/sensorAlarmRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增传感器报警记录
 * @param data
 */
export const addSensorAlarmRecord = (data: SensorAlarmRecordForm) => {
  return request({
    url: '/alarm/sensorAlarmRecord',
    method: 'post',
    data: data
  });
};

/**
 * 修改传感器报警记录
 * @param data
 */
export const updateSensorAlarmRecord = (data: SensorAlarmRecordForm) => {
  return request({
    url: '/alarm/sensorAlarmRecord',
    method: 'put',
    data: data
  });
};

/**
 * 删除传感器报警记录
 * @param id
 */
export const delSensorAlarmRecord = (id: string | number | Array<string | number>) => {
  return request({
    url: '/alarm/sensorAlarmRecord/' + id,
    method: 'delete'
  });
};
