import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { UnitsProjectScheduleVO, UnitsProjectScheduleForm, UnitsProjectScheduleQuery } from '@/api/third/unitsProjectSchedule/types';

/**
 * 查询第三方单位项目进度列表
 * @param query
 * @returns {*}
 */

export const listUnitsProjectSchedule = (query?: UnitsProjectScheduleQuery): AxiosPromise<UnitsProjectScheduleVO[]> => {
  return request({
    url: '/third/unitsProjectSchedule/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方单位项目进度列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllUnitsProjectSchedule = (query?: UnitsProjectScheduleQuery): AxiosPromise<UnitsProjectScheduleVO[]> => {
  return request({
    url: '/third/unitsProjectSchedule/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方单位项目进度详细
 * @param id
 */
export const getUnitsProjectSchedule = (id: string | number): AxiosPromise<UnitsProjectScheduleVO> => {
  return request({
    url: '/third/unitsProjectSchedule/' + id,
    method: 'get'
  });
};

/**
 * 新增第三方单位项目进度
 * @param data
 */
export const addUnitsProjectSchedule = (data: UnitsProjectScheduleForm) => {
  return request({
    url: '/third/unitsProjectSchedule',
    method: 'post',
    data: data
  });
};

/**
 * 修改第三方单位项目进度
 * @param data
 */
export const updateUnitsProjectSchedule = (data: UnitsProjectScheduleForm) => {
  return request({
    url: '/third/unitsProjectSchedule',
    method: 'put',
    data: data
  });
};

/**
 * 删除第三方单位项目进度
 * @param id
 */
export const delUnitsProjectSchedule = (id: string | number | Array<string | number>) => {
  return request({
    url: '/third/unitsProjectSchedule/' + id,
    method: 'delete'
  });
};
