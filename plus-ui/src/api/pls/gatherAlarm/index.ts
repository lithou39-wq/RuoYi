import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { GatherAlarmVO, GatherAlarmForm, GatherAlarmQuery } from '@/api/pls/gatherAlarm/types';

/**
 * 查询人员聚集数据列表
 * @param query
 * @returns {*}
 */

export const listGatherAlarm = (query?: GatherAlarmQuery): AxiosPromise<GatherAlarmVO[]> => {
  return request({
    url: '/pls/gatherAlarm/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询人员聚集数据详细
 * @param id
 */
export const getGatherAlarm = (id: string | number): AxiosPromise<GatherAlarmVO> => {
  return request({
    url: '/pls/gatherAlarm/' + id,
    method: 'get'
  });
};

/**
 * 新增人员聚集数据
 * @param data
 */
export const addGatherAlarm = (data: GatherAlarmForm) => {
  return request({
    url: '/pls/gatherAlarm',
    method: 'post',
    data: data
  });
};

/**
 * 修改人员聚集数据
 * @param data
 */
export const updateGatherAlarm = (data: GatherAlarmForm) => {
  return request({
    url: '/pls/gatherAlarm',
    method: 'put',
    data: data
  });
};

/**
 * 删除人员聚集数据
 * @param id
 */
export const delGatherAlarm = (id: string | number | Array<string | number>) => {
  return request({
    url: '/pls/gatherAlarm/' + id,
    method: 'delete'
  });
};
