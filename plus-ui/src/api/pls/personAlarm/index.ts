import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PersonAlarmVO, PersonAlarmForm, PersonAlarmQuery } from '@/api/pls/personAlarm/types';

/**
 * 查询人员报警数据列表
 * @param query
 * @returns {*}
 */

export const listPersonAlarm = (query?: PersonAlarmQuery): AxiosPromise<PersonAlarmVO[]> => {
  return request({
    url: '/pls/personAlarm/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询人员报警数据详细
 * @param id
 */
export const getPersonAlarm = (id: string | number): AxiosPromise<PersonAlarmVO> => {
  return request({
    url: '/pls/personAlarm/' + id,
    method: 'get'
  });
};

/**
 * 新增人员报警数据
 * @param data
 */
export const addPersonAlarm = (data: PersonAlarmForm) => {
  return request({
    url: '/pls/personAlarm',
    method: 'post',
    data: data
  });
};

/**
 * 修改人员报警数据
 * @param data
 */
export const updatePersonAlarm = (data: PersonAlarmForm) => {
  return request({
    url: '/pls/personAlarm',
    method: 'put',
    data: data
  });
};

/**
 * 删除人员报警数据
 * @param id
 */
export const delPersonAlarm = (id: string | number | Array<string | number>) => {
  return request({
    url: '/pls/personAlarm/' + id,
    method: 'delete'
  });
};
