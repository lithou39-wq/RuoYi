import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { AlarmSensorPushCountVO } from './types';

/**
 * 查询感知报警推送统计（含统计卡片、企业排行、实时列表）
 * @param query
 * @returns {*}
 */
export const getSensorPushCount = (query?: any): AxiosPromise<AlarmSensorPushCountVO> => {
  return request({
    url: '/alarm/sensorPushCount',
    method: 'get',
    params: query
  });
};
