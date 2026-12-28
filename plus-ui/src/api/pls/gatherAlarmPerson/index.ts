import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { GatherAlarmPersonVO, GatherAlarmPersonForm, GatherAlarmPersonQuery } from '@/api/pls/gatherAlarmPerson/types';

/**
 * 查询聚集报警人员列表
 * @param query
 * @returns {*}
 */

export const listGatherAlarmPerson = (query?: GatherAlarmPersonQuery): AxiosPromise<GatherAlarmPersonVO[]> => {
  return request({
    url: '/pls/gatherAlarmPerson/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询聚集报警人员列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllGatherAlarmPerson = (query?: GatherAlarmPersonQuery): AxiosPromise<GatherAlarmPersonVO[]> => {
  return request({
    url: '/pls/gatherAlarmPerson/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询聚集报警人员详细
 * @param id
 */
export const getGatherAlarmPerson = (id: string | number): AxiosPromise<GatherAlarmPersonVO> => {
  return request({
    url: '/pls/gatherAlarmPerson/' + id,
    method: 'get'
  });
};

/**
 * 新增聚集报警人员
 * @param data
 */
export const addGatherAlarmPerson = (data: GatherAlarmPersonForm) => {
  return request({
    url: '/pls/gatherAlarmPerson',
    method: 'post',
    data: data
  });
};

/**
 * 修改聚集报警人员
 * @param data
 */
export const updateGatherAlarmPerson = (data: GatherAlarmPersonForm) => {
  return request({
    url: '/pls/gatherAlarmPerson',
    method: 'put',
    data: data
  });
};

/**
 * 删除聚集报警人员
 * @param id
 */
export const delGatherAlarmPerson = (id: string | number | Array<string | number>) => {
  return request({
    url: '/pls/gatherAlarmPerson/' + id,
    method: 'delete'
  });
};
