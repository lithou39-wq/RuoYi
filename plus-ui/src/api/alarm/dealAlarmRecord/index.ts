import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { DealAlarmRecordVO, DealAlarmRecordForm, DealAlarmRecordQuery } from '@/api/alarm/dealAlarmRecord/types';

/**
 * 查询报警处理记录列表
 * @param query
 * @returns {*}
 */

export const listDealAlarmRecord = (query?: DealAlarmRecordQuery): AxiosPromise<DealAlarmRecordVO[]> => {
  return request({
    url: '/alarm/dealAlarmRecord/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询报警处理记录详细
 * @param id
 */
export const getDealAlarmRecord = (id: string | number): AxiosPromise<DealAlarmRecordVO> => {
  return request({
    url: '/alarm/dealAlarmRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增报警处理记录
 * @param data
 */
export const addDealAlarmRecord = (data: DealAlarmRecordForm) => {
  return request({
    url: '/alarm/dealAlarmRecord',
    method: 'post',
    data: data
  });
};

/**
 * 修改报警处理记录
 * @param data
 */
export const updateDealAlarmRecord = (data: DealAlarmRecordForm) => {
  return request({
    url: '/alarm/dealAlarmRecord',
    method: 'put',
    data: data
  });
};

/**
 * 删除报警处理记录
 * @param id
 */
export const delDealAlarmRecord = (id: string | number | Array<string | number>) => {
  return request({
    url: '/alarm/dealAlarmRecord/' + id,
    method: 'delete'
  });
};

/**
 * 查询报警处理记录列表
 * @param query
 * @returns {*}
 */

export const getDealAlarmRecordByAlarm = (query?: any): AxiosPromise<any> => {
  return request({
    url: '/alarm/dealAlarmRecord/getByAlarmId',
    method: 'get',
    params: query
  });
};
