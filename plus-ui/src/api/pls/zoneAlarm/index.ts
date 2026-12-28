import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { ZoneAlarmVO, ZoneAlarmForm, ZoneAlarmQuery } from '@/api/pls/zoneAlarm/types';

/**
 * 查询区域报警数据列表
 * @param query
 * @returns {*}
 */

export const listZoneAlarm = (query?: ZoneAlarmQuery): AxiosPromise<ZoneAlarmVO[]> => {
  return request({
    url: '/pls/zoneAlarm/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询区域报警数据详细
 * @param id
 */
export const getZoneAlarm = (id: string | number): AxiosPromise<ZoneAlarmVO> => {
  return request({
    url: '/pls/zoneAlarm/' + id,
    method: 'get'
  });
};

/**
 * 新增区域报警数据
 * @param data
 */
export const addZoneAlarm = (data: ZoneAlarmForm) => {
  return request({
    url: '/pls/zoneAlarm',
    method: 'post',
    data: data
  });
};

/**
 * 修改区域报警数据
 * @param data
 */
export const updateZoneAlarm = (data: ZoneAlarmForm) => {
  return request({
    url: '/pls/zoneAlarm',
    method: 'put',
    data: data
  });
};

/**
 * 删除区域报警数据
 * @param id
 */
export const delZoneAlarm = (id: string | number | Array<string | number>) => {
  return request({
    url: '/pls/zoneAlarm/' + id,
    method: 'delete'
  });
};
